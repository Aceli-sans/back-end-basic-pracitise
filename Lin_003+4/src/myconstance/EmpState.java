package myconstance;

public enum EmpState {
    SUCCESS(){
        @Override
        public String toString() {
            return "SUCCESS";
        }
    },
    FAILURE() {
        @Override
        public String toString() {
            return "FAILURE";
        }
    },
    FREEZE(){
        @Override
        public String toString() {
            return "FREEZE";
        }
    }
}
