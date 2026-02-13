import java.awt.*;
import java.io.*;
import java.util.EventObject;

class StudentFile extends Frame {
    TextField number, name, marks;
    Button enter, done;
    Label numLable, nameLabel, markLabel;
    DataOutputStream dos;

    public StudentFile() {
        super("Create Student File");
    }

    public void setup() {
        resize(400, 200);
        setLayout(new GridLayout(4, 2));
        number = new TextField(25);
        numLable = new Label("Roll Number");
        name = new TextField(25);
        nameLabel = new Label("Student name");
        marks = new TextField(25);
        markLabel = new Label("Marks");
        enter = new Button("ENTER");
        done = new Button("DONE");
        add(numLable);
        add(number);
        add(nameLabel);
        add(name);
        add(markLabel);
        add(marks);
        add(enter);
        add(done);
        show();
        try {
            dos = new DataOutputStream(new FileOutputStream("student.dat"));
        } catch (IOException e) {
            System.out.println(e.toString());
            System.exit(1);
        }
    }

    public void addRecord() {
        int num;
        Double d;
        num = (new Integer(number.getText()).intValue());
        try {
            dos.writeInt(num);
            dos.writeUTF(name.getText());
            d = new Double(marks.getText());
            dos.writeDouble(d.doubleValue());
        } catch (Exception e) {
            number.setText(" ");
            name.setText(" ");
            marks.setText(" ");
        }
    }
        public void cleanup(){
            if(! number.getText().equals(" ")){
                addRecord();
            }
            try {
                dos.flush();
                dos.close();
            } catch (Exception e) {
            }
            }

    public boolean action(Event event, EventObject o) {
        if (event.target instanceof Button) {
            if (event.arg.equals("ENTER")) {
                addRecord();
                return true;

            }

        }
        return super.action(event, o);
    }

    public boolean handleEvent(Event event) {
        if (event.target instanceof Button) {
            if (event.arg.equals("DONE")) {
                cleanup();
                System.exit(0);
                return true;

            }

        }
        return super.handleEvent(event);
    }

    public static void main(String[] args) {
        StudentFile student = new StudentFile();
        student.setup();
    }
            
    }

