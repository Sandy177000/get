package com.example.getMeWebsite.controller;

import com.example.getMeWebsite.service.WebsiteService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebsiteController {

    String landingPage = """
            <!DOCTYPE html>
                <html lang="en">
                <head>
                <meta charset="UTF-8" />
                <title>Get Me a Website!</title>
                <style>
                    body {
                    margin: 0;
                    font-family: 'Comic Sans MS', cursive, sans-serif;
                    background: linear-gradient(to right, #FFDEE9, #B5FFFC);
                    display: flex;
                    flex-direction: column;
                    align-items: center;
                    justify-content: center;
                    height: 100vh;
                    color: #333;
                    }

                    h1 {
                    font-size: 3em;
                    margin-bottom: 0.5em;
                    text-shadow: 2px 2px #fff;
                    }

                    p {
                    font-size: 1.2em;
                    margin-bottom: 2em;
                    max-width: 500px;
                    text-align: center;
                    }

                    button {
                    background-color: #ff69b4;
                    color: white;
                    border: none;
                    padding: 15px 30px;
                    border-radius: 25px;
                    font-size: 1.2em;
                    cursor: pointer;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
                    transition: transform 0.2s ease-in-out;
                    }

                    button:hover {
                    transform: scale(1.05);
                    }

                    #surprise {
                    margin-top: 2em;
                    font-size: 1.1em;
                    color: #444;
                    display: none;
                    }
                </style>
                </head>
                <body>
                <h1>🚀 Get Me a Website!</h1>
                <p>One click away from building the silliest, funniest, most fabulous web pages ever created by a robot with questionable humor taste.</p>
                <button onclick="showSurprise()">Click Me for Fun!</button>

                <div id="surprise">🎉 Surprise! You just got yourself a 100% imaginary website. Go tell your friends. Or don't. 😂</div>

                <script>
                    function showSurprise() {
                    document.getElementById('surprise').style.display = 'block';
                    }
                </script>
                </body>
                </html>

            """;
    private final WebsiteService websiteService;

    public WebsiteController(WebsiteService websiteService) {
        this.websiteService = websiteService;
    }

    @GetMapping(value = "/{param}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getWebsite(@PathVariable String param) {
        if (param == null || param.trim().isEmpty()) {
            return ResponseEntity.ok(landingPage);
        }
        String html = websiteService.generateWithGemini(param);
        return ResponseEntity.ok(html);
    }
}
