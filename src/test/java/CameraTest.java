import nu.pattern.OpenCV;
import org.opencv.videoio.VideoCapture;

public class CameraTest {
    public static void main(String[] args) {
        try {
            nu.pattern.OpenCV.loadLocally();
        } catch (Throwable e) {
            System.out.println("Local load failed, trying shared...");
            nu.pattern.OpenCV.loadShared();
        }

        VideoCapture camera = new VideoCapture(0); // 0 is usually the default laptop webcam

        if (camera.isOpened()) {
            System.out.println("Camera is working! You are ready for the next phase.");
        } else {
            System.out.println("Camera not found. Check permissions.");
        }
        camera.release();
    }
}
