public class Post {
    public class post {
        private User poster;
        private String message;

        public post(User poster, String message) {
            this.message = message;
            this.poster = poster;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String name) {
            this.message = message;
        }

        public User getPoster() {
            return poster;
        }

        public void setPoster(User poster) {
            this.poster = poster;
        }
    }
}
