package lsp.good_practice;

public class Main {
    public static void main(String[] args) {

        SocialMedia insta = new Instagram();
        insta.chat();

        Instagram ig = new Instagram();
        ig.postStory();

        SocialMedia wp = new WhatsApp();
        wp.chat();
    }
}
