package lsp.good_practice;

interface StoryFeature {
    public void postStory();
}

public abstract class SocialMedia {
    public abstract void chat();}

class Instagram extends SocialMedia implements StoryFeature {

    @Override
    public void chat() {
        System.out.println("Chatting...");
    }

    @Override
    public void postStory() {
        System.out.println("Story posted!");
    }
}

class WhatsApp extends SocialMedia {
    @Override
    public void chat() {
        System.out.println("Chatting...");
    }
}


