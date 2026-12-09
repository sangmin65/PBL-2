package LMS.DataBase;

import LMS.MyClass.DB_Element;
import java.util.*;
/**
 * LibDB - ArrayList<T>를 이용하여 Book, User 객체를 저장하고 관리하는 제너릭 클래스.
 *
 * @author (2022320029_이상민)
 * @version (2026.12.09)
 */
public class LibDB<T extends DB_Element>
{
    private ArrayList<T> db;  // 객체를 저장하는 목록

    /**
     * LibDB 클래스의 객체 생성자
     */
    public LibDB()
    {
        db = new ArrayList<T>();
    }

    /**
     * addElement() - 전달받은 객체를 목록에 추가하는 메소드
     *
     *
     * @param  element 목록에 추가할 객체.
     */
    public void addElement(T element)
    {
        db.add(element);
    }

    /**
     * findElement() - 목록을 순회하며 ID를 비교, 일치하는 객체 반환. 없을 경우 null을 반환하는 메소드.
     *
     * @param  id   검색할 객체의 ID
     * @return   ID가 일치하는 객체. 없을 시 null
     */
    public T findElement(String id)
    {
        for (T element: db){
            if(element.getID().equals(id)){
                return element;
            }
        }

        return null;
    }

    /**
     * getElementArray() - 데이터베이스에 저장된 전체 목록을 반환하는 메소드.
     *
     *
     * @return   저장된 객체들을 담고 있는 목록.
     */
    public ArrayList<T> getElementArray()
    {
        return db;
    }

    /**
     * printAllElement() - 저장된 모든 객체의 정보를 출력하는 메소드.
     *
     */
    public void printAllElements()
    {
        for (T element : db){
            System.out.println(element);
        }
    }
}