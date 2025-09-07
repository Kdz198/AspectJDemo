package HoangTuGio.Org;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class LoggingAspect {

    // A: Pointcut cho tất cả method trong OrderService
    @Pointcut("execution(* HoangTuGio.Org.OrderService.*(..))")
    public void orderServiceMethods() {}

    // B: Pointcut riêng cho saveOrder()
    @Pointcut("execution(* HoangTuGio.Org.OrderService.saveOrder(..))")
    public void saveOrderMethod() {}

    // C: Pointcut riêng cho cancelOrder()
    @Pointcut("execution(* HoangTuGio.Org.OrderService.cancelOrder(..))")
    public void cancelOrderMethod() {}

    // D: Pointcut qua annotation (marker)
    @Pointcut("@annotation(java.lang.Deprecated)")
    public void deprecatedMethods() {}

    // ========== ADVICE ==========

    // A1 - Before all OrderService methods
//    @Before("orderServiceMethods()")
//    public void logBeforeAll() {
//        System.out.println("[A1 - Before] Any OrderService method");
//    }

    // A2 - After all OrderService methods
//    @After("orderServiceMethods()")
//    public void logAfterAll() {
//        System.out.println("[A2 - After] Any OrderService method");
//    }

    // B1 - Around saveOrder()
    @Around("saveOrderMethod()")
    public void logAroundSave(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("[B1 - Around Before] saveOrder()");
        Object result = pjp.proceed();
        System.out.println(result);
        System.out.println("[B1 - Around After] saveOrder()");

    }

    // C1 - Before cancelOrder()
    @Before("cancelOrderMethod()")
    public void logBeforeCancel() {
        System.out.println("[C1 - Before] cancelOrder()");
    }

    // D1 - AfterReturning với Deprecated methods
    @AfterReturning("deprecatedMethods()")
    public void logAfterDeprecated() {
        System.out.println("[D1 - AfterReturning] Deprecated method executed");
    }
}
