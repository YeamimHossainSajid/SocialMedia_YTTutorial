package com.example.SocialMedia.payload.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NoteSharingRequest {
    private String title;
    private String content;
    private Long authorId;
}
