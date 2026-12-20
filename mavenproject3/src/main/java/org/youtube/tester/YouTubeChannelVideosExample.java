/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.tester;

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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class YouTubeChannelVideosExample {

    private static final String API_KEY = "AIzaSyBeoDDCim84IiEyexFm_W-0NYk-dd-t3i8";
    String apiKey = "AIzaSyBeoDDCim84IiEyexFm_W-0NYk-dd-t3i8";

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

    public static void main(String[] args) throws Exception {
        YouTube youtube = getYouTubeService();
        String channelId = "UCrPKCb3MYelENwbYob1FJJQ"; // GoogleDevelopers channel ID

        // 1. Fetch channel details by channel ID
        ChannelListResponse channelResponse = youtube.channels()
                .list(Collections.singletonList("snippet"))
                .setId(Collections.singletonList(channelId))
                .setKey(API_KEY)
                .execute();

        if (channelResponse.getItems() != null && !channelResponse.getItems().isEmpty()) {
            Channel channel = channelResponse.getItems().get(0);
            System.out.println("Channel: " + channel.getSnippet().getTitle());
        }

        // 2. Search for videos belonging to the channel ID to collect video IDs
        SearchListResponse searchResponse = youtube.search()
                .list(Collections.singletonList("id,snippet"))
                .setChannelId(channelId)
                .setType(Collections.singletonList("video"))
                .setMaxResults(10L)
                .setKey(API_KEY)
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
                    .setKey(API_KEY)
                    .execute();

            for (Video video : videoResponse.getItems()) {
                System.out.printf("Video ID: %s | Title: %s%n",
                        video.getId(), video.getSnippet().getTitle());
                VideoSnippet snippet = video.getSnippet();
                if (snippet != null) {
                     System.out.println("***************** " );
                    System.out.println("Title: " + snippet.getTitle());
                    System.out.println("Description: " + snippet.getDescription());
                    System.out.println("Channel Title: " + snippet.getChannelTitle());
                    System.out.println("Channel ID: " + snippet.getChannelId());
                    System.out.println("Category ID: " + snippet.getCategoryId());
                    System.out.println("Published At: " + snippet.getPublishedAt());
                    System.out.println("Tags: " + snippet.getTags());
                     System.out.println("***************** " );
                }
            }
        }
    }
}
