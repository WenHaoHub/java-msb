package com.msb.test;

import com.msb.mapper.BookMapper;
import com.msb.pojo.Book;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

public class Test3 {
    public static void main(String[] args) throws IOException {
        //指定核心配置文件的路径：
        String resource = "mybatis.xml";
        //获取加载配置文件的输入流：
        InputStream inputStream = Resources.getResourceAsStream(resource);
        //加载配置文件，创建工厂类
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //通过工厂类获取一个会话：
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //动态代理模式？BookMapper mapper = BookMapper实现类
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        Book b = new Book();
        b.setId(3);
        b.setName("红高粱");
        b.setAuthor("莫言");
        b.setPrice(46.7);
        int n = mapper.insertBook(b);
        if(n > 0){
            System.out.println("数据插入成功！");
        }

        //事务相关的操作：
        sqlSession.commit();

        //关闭资源：
        sqlSession.close();
    }
}
