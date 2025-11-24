package co.istad.libraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class MemberDatabase {
    private List<Member> members;

    public MemberDatabase() {
        members = new ArrayList<>();

        Member member1 = new Member();
        member1.setId(1);
        member1.setName("kola");
        member1.setGender("male");

        members.add(member1);
    }

    public List<Member> getMembers() {
        return members;
    }

    private int autoId() {
        return members.size() + 1;
    }
}
