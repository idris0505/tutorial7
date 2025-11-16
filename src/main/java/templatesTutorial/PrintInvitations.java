package templatesTutorial;

import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;

import java.beans.XMLDecoder;
import java.io.*;
import java.nio.file.Files;
import java.util.List;

public class PrintInvitations {

    public static void main(String[] args) throws Exception {

        List<Person> people;
        try (XMLDecoder dec = new XMLDecoder(
                new BufferedInputStream(
                        Files.newInputStream(new File("friends.xml").toPath())))) {
            people = (List<Person>) dec.readObject();
        }

        VelocityEngine engine = new VelocityEngine();
        engine.init();

        String template =
                "To\n$person.firstName $person.name\n$person.address.number $person.address.street\n$person.address.town\n\n" +
                        "Dear $person.firstName,\n\n" +
                        "I would like to invite you to a party this Saturday, 8PM at my place.\n\n" +
                        "Cheers,me\n\n"+"----------------------------------------------------------------\n\f";


        try (PrintWriter out = new PrintWriter(
                new BufferedWriter(new FileWriter("invitations.txt")))) {
            for (Person p : people) {
                VelocityContext ctx = new VelocityContext();
                ctx.put("person", p);
                StringWriter sw = new StringWriter();
                engine.evaluate(ctx, sw, "invite", template);
                out.print(sw.toString());
            }
        }
    }
}