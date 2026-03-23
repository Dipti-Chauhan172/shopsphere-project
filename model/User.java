package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String name;
    @Indexed(unique = true)
    private String email;
    private String password;
    private String role = "USER";
    private String phone;
    private List<Address> addresses;
    private boolean active = true;
    private boolean enabled = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    public User() {}

    public User(String id, String name, String email, String password, String role, String phone,
                List<Address> addresses, boolean active, boolean enabled, LocalDateTime createdAt) {
        this.id = id; this.name = name; this.email = email; this.password = password;
        this.role = role; this.phone = phone; this.addresses = addresses;
        this.active = active; this.enabled = enabled; this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static UserBuilder builder() { return new UserBuilder(); }

    public static class UserBuilder {
        private String id, name, email, password, role = "USER", phone;
        private List<Address> addresses;
        private boolean active = true, enabled = true;
        private LocalDateTime createdAt = LocalDateTime.now();
        public UserBuilder id(String v) { id = v; return this; }
        public UserBuilder name(String v) { name = v; return this; }
        public UserBuilder email(String v) { email = v; return this; }
        public UserBuilder password(String v) { password = v; return this; }
        public UserBuilder role(String v) { role = v; return this; }
        public UserBuilder phone(String v) { phone = v; return this; }
        public UserBuilder addresses(List<Address> v) { addresses = v; return this; }
        public UserBuilder active(boolean v) { active = v; return this; }
        public UserBuilder enabled(boolean v) { enabled = v; return this; }
        public UserBuilder createdAt(LocalDateTime v) { createdAt = v; return this; }
        public User build() { return new User(id, name, email, password, role, phone, addresses, active, enabled, createdAt); }
    }

    public static class Address {
        private String street, city, state, pincode, country = "India";
        private boolean isDefault = false;
        public Address() {}
        public Address(String street, String city, String state, String pincode, String country, boolean isDefault) {
            this.street = street; this.city = city; this.state = state;
            this.pincode = pincode; this.country = country; this.isDefault = isDefault;
        }
        public String getStreet() { return street; }
        public void setStreet(String v) { street = v; }
        public String getCity() { return city; }
        public void setCity(String v) { city = v; }
        public String getState() { return state; }
        public void setState(String v) { state = v; }
        public String getPincode() { return pincode; }
        public void setPincode(String v) { pincode = v; }
        public String getCountry() { return country; }
        public void setCountry(String v) { country = v; }
        public boolean isDefault() { return isDefault; }
        public void setDefault(boolean v) { isDefault = v; }
    }
}
