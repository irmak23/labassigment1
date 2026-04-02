package dip.good_practice;

public class Notific{
        private MessageService service;

        public Notific(MessageService service) {
            this.service = service;
        }

        public void notify(String message) {
            service.send(message);
        }
    }


