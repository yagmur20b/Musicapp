class Song {
    String name;
    String type;
    int duration;
    int likes;

    public Song(String name, String type, int duration, int likes) {
        this.name = name;
        this.type = type;
        this.duration = duration;
        this.likes = likes;
    }

    public void print() {
        System.out.println(name + " | " + type + " | Süre: " + duration + " | Likes: " + likes);
    }
}
