import java.text.DecimalFormat;

public class ControlUnit implements RobotActions {
    private final String version;
    private final Robot robot;

    public ControlUnit(String version, Robot robot) {
        this.version = version;
        this.robot = robot;
    }

    @Override
    public boolean sense() {
        System.out.println("Sensing");
        return this.robot.sense();
    }

    @Override
    public boolean plan() {
        return this.robot.plan();
    }

    @Override
    public boolean act() {
        return this.robot.act();
    }

    public void execute() {
        DecimalFormat df = new DecimalFormat("0.00");
        for (int i = 0; i < 10; i++) {
            System.out.println(" -------- control loop -------- " + i);
            System.out.println("Sensing");
            String formattedtrueDistence = df.format(Loesung10.trueDistance);
            System.out.println( " Hindernis ist "+ formattedtrueDistence);

            if ( robot.sense() ) {
                System.out.println(" Rroboter fährt weiter ");
                robot.plan();
                double sensedDistance = robot.planDistance;
                String formattedDistance = df.format(sensedDistance);
                System.out.println("Planning: " + formattedDistance );

                robot.act();
                System.out.println("Acting: " + formattedDistance);
            }
            else {
                break;
            }

        }

    }
    }


