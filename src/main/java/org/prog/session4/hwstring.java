package org.prog.session4;

public class hwstring {
    public static void main(String[] args) {
        String[] emails = new String[]{
                "abcdefg@gmail.com", //+
                "a@gmail.com", //-
                "josh@@gmail.com", //-
                "janegmail.com", // -
                "pete@gmail.com", //+
                "zoe@gmailcom", //-
                "steve@outlook.com", //+
                "abcd@a.a", //+
                "abcd.a@fakemail" //-

        };
    for (int i = 0; i < emails.length; i++) {
        String email = emails[i];
        if (email.indexOf(".") < email.indexOf("@")) {
                continue;
        }

        if (!email.contains(".")) {
            continue;
        }
        if (email.indexOf("@") < 3) {
            continue;
        }
       if (email.indexOf("@") != email.lastIndexOf("@")) {
           continue;
       }
         System.out.println(email);

    }
}
}
