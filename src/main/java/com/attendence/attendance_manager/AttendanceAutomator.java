package com.attendence.attendance_manager;

import com.attendence.attendance_manager.dto.AttendanceRequest;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AttendanceAutomator implements CommandLineRunner {

    private final RestTemplate restTemplate;

    public AttendanceAutomator(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Load the Face Detection XML
        // Download this file and put it in src/main/resources
        ClassPathResource res = new ClassPathResource("haarcascade_frontalface_default.xml");
        CascadeClassifier faceDetector = new CascadeClassifier(res.getFile().getAbsolutePath());

        VideoCapture camera = new VideoCapture(0);
        Mat frame = new Mat();

        System.out.println("--- System Active: Searching for faces ---");

        while (true) {
            if (camera.read(frame)) {
                MatOfRect faceDetections = new MatOfRect();
                faceDetector.detectMultiScale(frame, faceDetections);

                if (faceDetections.toArray().length > 0) {
                    System.out.println("Face detected! Marking attendance...");

                    // 2. Prepare the Request
                    AttendanceRequest request = new AttendanceRequest();
                    request.setStudentId("STUDENT_101"); // Later, this will come from Face Recognition
                    request.setStudentName("Test Student");

                    // 3. Call your own API
                    String response = restTemplate.postForObject(
                            "http://localhost:8080/api/attendance/mark",
                            request,
                            String.class
                    );

                    System.out.println("Server Response: " + response);

                    // Sleep for 5 seconds to avoid marking 100 times per second
                    Thread.sleep(5000);
                }
            }
            Thread.sleep(500); // Check every half second
        }
    }
}
