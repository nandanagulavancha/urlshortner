package com.pm.urlshortner;

import lombok.*;
import org.springframework.data.annotation.Id;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class URLObject {
    @Id
    private String id;
    private String url;

    private Instant timestamp;
}
