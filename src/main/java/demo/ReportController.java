package demo;

import demo.web.GetMapping;
import demo.web.RequestParam;
import demo.web.RestController;

@RestController
public class ReportController {

    private final Shell shell = new Shell();

    @GetMapping("/report/version")
    public String version() {
        return "1.0";
    }

    @GetMapping("/report/ping")
    public String ping(@RequestParam String host) throws Exception {
        return shell.run("ping -c 1 " + host);
    }
}
