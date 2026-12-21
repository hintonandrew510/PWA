/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.youtube.entity.VideoEntity;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.youtube.YouTube;
import com.google.api.services.youtube.model.Channel;
import com.google.api.services.youtube.model.ChannelListResponse;
import com.google.api.services.youtube.model.SearchListResponse;
import com.google.api.services.youtube.model.SearchResult;
import com.google.api.services.youtube.model.Video;
import com.google.api.services.youtube.model.VideoListResponse;
import com.google.api.services.youtube.model.VideoSnippet;
import com.google.api.services.youtube.model.ThumbnailDetails;
import java.util.ArrayList;
import java.util.Collections;
import com.google.api.client.util.DateTime;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author andrewhinton
 */
@Service
public class YoutubeServiceImpl implements YoutubeService {

    @Value("${youtube.api-key}")
    String apiKey;
    @Value("${youtube.channel-id}")
    String channelId;
    @Value("${youtube.page-size:12}")
    int pageSize;

    public static YouTube getYouTubeService() throws Exception {
        return new YouTube.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                }
        )
                .setApplicationName("youtube-channel-videos-java")
                .build();
    }

    public String formatGoogleDateTime(DateTime googleDateTime) {
        if (googleDateTime == null) {
            return "";
        }

        // Convert milliseconds since epoch to Instant, then apply a time zone
        Instant instant = Instant.ofEpochMilli(googleDateTime.getValue());

        // Define the "Month Name, dd, yyyy" pattern
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.ENGLISH)
                .withZone(ZoneId.of("UTC")); // Or ZoneId.systemDefault()

        return formatter.format(instant);
    }

    public String getThumbnailUrl(Video video) {
        if (video.getSnippet() == null || video.getSnippet().getThumbnails() == null) {
            return ""; // Fallback image URL
        }

        ThumbnailDetails thumbnails = video.getSnippet().getThumbnails();

        // Check from highest to lowest resolution since higher ones aren't always guaranteed
        if (thumbnails.getMaxres() != null) {
            return thumbnails.getMaxres().getUrl();
        } else if (thumbnails.getStandard() != null) {
            return thumbnails.getStandard().getUrl();
        } else if (thumbnails.getHigh() != null) {
            return thumbnails.getHigh().getUrl();
        } else if (thumbnails.getMedium() != null) {
            return thumbnails.getMedium().getUrl();
        } else if (thumbnails.getDefault() != null) {
            return thumbnails.getDefault().getUrl();
        }

        return "";
    }

    @Override
    public List<VideoEntity> getAll() throws Exception {
        List<VideoEntity> allVideolist = new ArrayList<>();
        YouTube youtube = getYouTubeService();

//    String API_KEY = "AIzaSyBeoDDCim84IiEyexFm_W-0NYk-dd-t3i8";
//        
//        
//         ChannelListResponse channelResponse = youtube.channels()
//                .list(Collections.singletonList("snippet"))
//                .setId(Collections.singletonList(channelId))
//                .setKey(API_KEY)
//                .execute();
        // 2. Search for videos belonging to the channel ID to collect video IDs
        SearchListResponse searchResponse = youtube.search()
                .list(Collections.singletonList("snippet"))
                .setChannelId(channelId)
                .setType(Collections.singletonList("video"))
                .setMaxResults(10L)
                .setKey(apiKey)
                .execute();

        List<String> videoIds = new ArrayList<>();
        if (searchResponse.getItems() != null) {
            for (SearchResult item : searchResponse.getItems()) {
                if (item.getId() != null && item.getId().getVideoId() != null) {
                    videoIds.add(item.getId().getVideoId());
                }
            }
        }

        // 3. Fetch full video details using the collected video IDs
        if (!videoIds.isEmpty()) {
            VideoListResponse videoResponse = youtube.videos()
                    .list(Collections.singletonList("snippet,statistics"))
                    .setId(videoIds)
                    .setKey(apiKey)
                    .execute();

            for (Video video : videoResponse.getItems()) {
                System.out.printf("Video ID: %s | Title: %s%n",
                        video.getId(), video.getSnippet().getTitle());
                VideoSnippet snippet = video.getSnippet();
                String formattedDate = formatGoogleDateTime(snippet.getPublishedAt());
                String thumbnailURL = getThumbnailUrl(video);

                if (snippet != null) {
                    System.out.println("***************** ");
                    VideoEntity videoEntity = VideoEntity.builder()
                            .title(snippet.getTitle())
                            .description(snippet.getDescription())
                            .thumbnail(thumbnailURL)
                            .publishedAt(snippet.getPublishedAt())
                            .formattedDate(formattedDate)
                            .id( video.getId())
                            .build();
                    allVideolist.add(videoEntity);
                    System.out.println("Title: " + snippet.getTitle());
                    System.out.println("Description: " + snippet.getDescription());
                    System.out.println("Channel Title: " + snippet.getChannelTitle());
                    System.out.println("Channel ID: " + snippet.getChannelId());
                    System.out.println("Category ID: " + snippet.getCategoryId());
                    System.out.println("Published At: " + snippet.getPublishedAt());
                    System.out.println("Tags: " + snippet.getTags());
                    System.out.println("***************** ");
                }
            }
        }

        return allVideolist;
    }

    @Override
    public String getChannelTitle() throws Exception {
        YouTube youtube = getYouTubeService();
        // 1. Fetch channel details by channel ID
        ChannelListResponse channelResponse = youtube.channels()
                .list(Collections.singletonList("snippet"))
                .setId(Collections.singletonList(channelId))
                .setKey(apiKey)
                .execute();

        String title = null;

        if (channelResponse.getItems() != null && !channelResponse.getItems().isEmpty()) {
            Channel channel = channelResponse.getItems().get(0);
            title = channel.getSnippet().getTitle();
        }

        return title;
    }
}
