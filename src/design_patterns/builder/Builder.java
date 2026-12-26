// package design_patterns.builder;

// public class Builder {

//     private String name;
//     private int psp;
//     private int batch;
//     private int gradyear;
//     private int mobileNo;
//     private String email;

//     public Builder setName(String name) {
//         this.name = name;
//         return this;
//     }

//     public Builder setPsp(int psp) {
//         this.psp = psp;
//         return this;
//     }

//     public Builder setBatch(int batch) {
//         this.batch = batch;
//         return this;
//     }

//     public Builder setGradyear(int gradyear) {
//         this.gradyear = gradyear;
//         return this;
//     }

//     public Builder setMobileNo(int mobileNo) {
//         this.mobileNo = mobileNo;
//         return this;
//     }

//     public Builder setEmail(String email) {
//         this.email = email;
//         return this;
//     }

//     public String getName() {
//         return name;
//     }

//     public int getPsp() {
//         return psp;
//     }

//     public int getBatch() {
//         return batch;
//     }

//     public int getGradyear() {
//         return gradyear;
//     }

//     public int getMobileNo() {
//         return mobileNo;
//     }

//     public String getEmail() {
//         return email;
//     }

//     public void validate() {
//         if (gradyear < 2022) {
//             throw new RuntimeException("Gradyear cannot be less than 2022");
//         }
//     }
    
//     public Student build() {
//         validate();
//         return new Student(this);
//     }


// }
