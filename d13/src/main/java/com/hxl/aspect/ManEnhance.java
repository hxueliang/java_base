package com.hxl.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/*
AOP:
    作用: 不改变源码的情况下对类中功能进行增强
    jdk提供了动态代理技术:
        代理：牛逼对象
        目标对象: 弱鸡对象
    核心思想: 学会创建代理:
        自己创建代理:
           Object proxy =  Proxy.newProxyInstance(ClassLoader loader, Class<?>[] interfaces, InvocationHandler h)

        让AOP帮你创建代理:
            概念:
                链接点: 指的所有的IOC容器中的所有类中的功能
                切入点: 哪些想要被增强的功能叫做切入点
                通知: 增强的逻辑
                织入类型: 增强逻辑的织入方式(前置, 后置, 环绕, .......)
                切面:  切入点 + 通知 + 织入类型
            总结: 我们只需要会写切面类, 告知增强加入到哪些切入点即可

        如何写切面呢
            步骤:
                1.导入AOP的起步依赖
                2.开启AOP, 在启动类上添加 @EnableAspectJAutoProxy  ==> 开启切面自动代理
                3.定义切面类, 使用 @Aspect 标注这个是一个切面类
                4.在切面类中定义方法, 方法上内部写增强逻辑,
                5.方法上使用 @Before 等标注织入类型的注解, 配置切入点表达式命中要增强的方法即可
                    @Before: 前置通知
                    @After: 后置通知
                    @AfterReturning: 返回通知
                    @AfterThrowing: 异常通知
                    @Around: 环绕通知：集成其他增强于一体的综合性注解
                        1.方法的必须有返回值类型，通常是Object类型
                        2.方法的参数列表必须是(ProceedingJoinPoint pjp)
                        3.方法体中通过pjp.proceed()来执行被增强的方法
        切入点如何编写
            1.切入点表达式：适合方法名规范的情况
                "execution( * com.hxl.aop.Man.joint(String, String))"
                [修饰符] 返回值类型 包名.类名.方法名(参数列表)
                public * com.hxl.aop.Man.joint(String, String)
                *: 匹配任意单级包，单个任意类名，单个任意方法名，包名类名方法名的一部分，单个参数
                    public * *.hxl.aop.Man.joint(String, String)
                    public * *.hxl.aop.*.joint(String, String)
                    public * *.hxl.aop.*.find*(String, String)
                    public * *.hxl.aop.*.find*(*, String)
                ..: 任意层级的包，任意个数的参数(一般要慎用或者不用，就算用一般也用在参数)
                     public * *..*.*(。。)
            2.注解方式：方法名不规范的情况
                注解本质是接口, 反编译后的结果
                    public interface Log extends java.lang.annotation.Annotation {
                        String name();
                    }
                步骤:
                    1.定义注解
                        @Retention(RetentionPolicy.RUNTIME) //注解必须在运行期有效
                        @Target(ElementType.METHOD) //注解只能修饰方法不能修饰其他内容
                        public @interface 注解名{
                            抽象方法;
                        }
                    2.使用注解
                        @注解名(对抽象方法返回值进行赋值即可)
                格式:
                    @Around("@annotation(注解的全类名)")
                    注意事项: 必须加载实现类上不能加在接口的方法上!!!!
 */

@Component
@Aspect // 标注是一个切面类
public class ManEnhance {

    @Around("@annotation(com.hxl.aspect.Log)") // @annotation代表使用注解方式，编写切入点
    public Object log(ProceedingJoinPoint pjp) {
        try {
            System.out.println("前置增强~~~@annotation");
            Object result = pjp.proceed();
            System.out.println("返回增强~~~@annotation");
            return result;
        } catch (Throwable e) {
            System.out.println("异常增强~~~@annotation");
            throw new RuntimeException(e);
        } finally {
            System.out.println("后置增强~~~@annotation");
        }
    }

    @Around("execution( * com.hxl.aop.Man.joint(String, String))")
    public Object all(ProceedingJoinPoint pjp) {
        try {
            System.out.println("前置增强~~~");
            Object[] args = pjp.getArgs();
            // 串改参数
            for (int i = 0; i < args.length; i++) {
                if (args[i] instanceof String) {
                    args[i] = ((String) args[i]).trim();
                }
            }
            Object result = pjp.proceed(args);
            // 串改返回值：
            if (result instanceof String) {
                result = "我们 = " + result;
            }
            System.out.println("返回增强~~~");
            return result;
        } catch (Throwable e) {
            System.out.println("异常增强~~~");
            throw new RuntimeException(e);
        } finally {
            System.out.println("后置增强~~~");
        }
    }

    @Around("execution( * com.hxl.aop.Man.fnB())")
    public Object around(ProceedingJoinPoint pjp) {
        try {
            System.out.println("前置增强~~~");
            Object result = pjp.proceed();
            System.out.println("返回增强~~~");
            return result;
        } catch (Throwable e) {
            System.out.println("异常增强~~~");
            throw new RuntimeException(e);
        } finally {
            System.out.println("后置增强~~~");
        }
    }

    /*
    @Before("execution( * com.hxl.aop.Man.fnB())")
    public void before() {
        System.out.println("前置增强~");
    }

    @After("execution( * com.hxl.aop.Man.fnB())")
    public void after() {
        System.out.println("后置增强~");
    }

    @AfterReturning("execution( * com.hxl.aop.Man.fnB())")
    public void afterReturning() {
        System.out.println("返回增强~");
    }

    @AfterThrowing("execution( * com.hxl.aop.Man.fnB())")
    public void afterThrowing() {
        System.out.println("异常增强~");
    }
    */
}
