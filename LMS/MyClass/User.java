package LMS.MyClass;

/**
 * User - DB_Element를 상속받아 User 정보를 저장하는 클래스.
 *
 * @author (2022320029_이상민)
 * @version (2026.12.09)
 */
public class User extends DB_Element
{
    private String userID;   // 이용자 ID
    private String name;     // 이름

    /**
     * User 클래스의 객체 생성자
     * 
     * @param  userID   이용자 ID
     * @param  name     이름
     */
    public User(String userID, String name)
    {
        this.userID = userID;
        this.name = name;
    }

    /**
     * getID() - DB_Element의 추상 메소드를 구현한 이용자 ID를 반환하는 메소드.
     *
     * @return   이용자 ID
     */
    @Override
    public String getID()
    {
        return userID;
    }

    /**
     * toString() - 이용자 정보를 문자열로 반환하는 메소드.
     *
     * @return    이용자 ID, 이름 문자열
     */
    @Override
    public String toString()
    {
        return userID + ", " + name;
    }

}