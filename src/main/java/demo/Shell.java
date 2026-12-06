package demo;

/** Legacy helper: runs a shell snippet. Intentionally unsafe; callers must never pass user input. */
public class Shell {

    public String run(String command) throws Exception {
        Process p = Runtime.getRuntime().exec(new String[] {"sh", "-c", "echo " + command});
        return new String(p.getInputStream().readAllBytes()).trim();
    }
}
