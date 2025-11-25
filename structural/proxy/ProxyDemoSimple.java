// ===== Subject Interface =====
interface Internet {
    void connect(String site);
}

// ===== Real Subject =====
class RealInternet implements Internet {
    public void connect(String site) {
        System.out.println("Connecting to: " + site);
    }
}

// ===== Proxy =====
class InternetProxy implements Internet {
    private RealInternet realInternet = new RealInternet();
    private String[] blockedSites = {"facebook", "instagram", "tiktok"};

    public void connect(String site) {
        System.out.println("Proxy: Checking access...");

        // check if site blocked
        for (String blocked : blockedSites) {
            if (site.equals(blocked)) {
                System.out.println("Access Denied to: " + site);
                return;
            }
        }

        realInternet.connect(site);  // delegate to real object
    }
}

// ===== Client =====
public class ProxyDemoSimple {
    public static void main(String[] args) {
        Internet net = new InternetProxy(); //Focus name of interface is used instead of realcard

        net.connect("google");     // allowed
        net.connect("facebook");   // blocked
        net.connect("youtube");    // allowed
    }
}
