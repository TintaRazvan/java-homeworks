import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(5, 2));

        JTextField speciesField = new JTextField("Species");
        JTextField ageField = new JTextField("Age");
        JTextField heightField = new JTextField("Height");
        JTextField branchesField = new JTextField("Branch");
        JButton saveButton = new JButton("Save");

        frame.add(new JLabel("Species"));
        frame.add(speciesField);
        frame.add(new JLabel("Age"));
        frame.add(ageField);
        frame.add(new JLabel("Height"));
        frame.add(heightField);
        frame.add(new JLabel("Branches Number"));
        frame.add(branchesField);
        frame.add(saveButton);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    String species = speciesField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    int height = Integer.parseInt(heightField.getText());
                    int branches = Integer.parseInt(branchesField.getText());

                    Tree tree=new Tree(species,age,branches,height);
                    FileOutputStream fos=new FileOutputStream("tree_ "+species+".dat");
                    ObjectOutputStream oos=new ObjectOutputStream(fos);
                    oos.writeObject(tree);
                    oos.close();
                    fos.close();
                    JOptionPane.showMessageDialog(frame, "Tree saved to tree_" + species + ".dat");
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(frame, "Species and age and height are not valid");

                }catch(IOException ex){
                    JOptionPane.showMessageDialog(frame, "Species and age and height are not valid");
                }
            }
        });
        frame.setVisible(true);
    }

}