package design_patterns.builder;

import java.util.Map;

public class Student {
    private String name;
    private int psp;
    private int batch;
    private int gradyear;
    private int mobileNo;
    private String email;

    public Student(String name, int psp, int batch, int gradyear, int mobileNo, String email) {
        this.name = name;
        this.psp = psp;
        this.batch = batch;
        this.gradyear = gradyear;
        this.mobileNo = mobileNo;
        this.email = email;
    }

    public Student(Map<String, Object> data) {
        this.name = (String) data.get("name");
        this.psp = (int) data.get("psp");
        this.batch = (int) data.get("batch");
        this.gradyear = (int) data.get("gradyear");
        this.mobileNo = (int) data.get("mobileNo");
        this.email = (String) data.get("email");
    }

    private Student(Builder builder) {
        this.name = builder.getName();
        this.psp = builder.getPsp();
        this.batch = builder.getBatch();
        this.gradyear = builder.getGradyear();
        this.mobileNo = builder.getMobileNo();
        this.email = builder.getEmail();
    }

    public static Builder getBuilder() {
        return new Builder();
    }



    static class Builder {

        private String name;
        private int psp;
        private int batch;
        private int gradyear;
        private int mobileNo;
        private String email;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setPsp(int psp) {
            this.psp = psp;
            return this;
        }

        public Builder setBatch(int batch) {
            this.batch = batch;
            return this;
        }

        public Builder setGradyear(int gradyear) {
            this.gradyear = gradyear;
            return this;
        }

        public Builder setMobileNo(int mobileNo) {
            this.mobileNo = mobileNo;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public String getName() {
            return name;
        }

        public int getPsp() {
            return psp;
        }

        public int getBatch() {
            return batch;
        }

        public int getGradyear() {
            return gradyear;
        }

        public int getMobileNo() {
            return mobileNo;
        }

        public String getEmail() {
            return email;
        }

        public void validate() {
            if (gradyear < 2022) {
                throw new RuntimeException("Gradyear cannot be less than 2022");
            }
        }
        
        public Student build() {
            validate();
            return new Student(this);
        }


    }
}
