package com.example.ru.itis503;

public class Group {
    private String groupName;
    private String[] members;
    public Group(String groupName) {
        this.groupName = groupName;
        this.members = new String[1000]; 
    }
    public String getGroupName() {
        return groupName;
    }

    public String addMember(String memberName) {
        for(int i = 0; i < members.length; i++) {
            if(members[i] == null) {
                members[i] = memberName;
                return memberName + " присоединился к группе " + groupName;
            }
        }
        return "Группа " + groupName + " полна. Не удалось добавить " + memberName;
    }

    public String[] getMembers() {
        return members;
    }
}
