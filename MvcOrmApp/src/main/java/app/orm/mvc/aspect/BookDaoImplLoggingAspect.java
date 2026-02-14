package app.orm.mvc.aspect;

import java.util.Arrays;
import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import app.orm.mvc.model.Book;

@Aspect
@Component
public class BookDaoImplLoggingAspect{
	
	@Before("execution(* app.orm.mvc.dao.BookDaoImpl.insertBook(..))")
	public void beforeInsert(JoinPoint jp) {
		System.out.println("\n Before insertBook: "+jp.getSignature().getName());
		
		 Object[] args = jp.getArgs();
		 Book book = (Book)args[0];
		 System.out.println(book);
	}
	
	@After("execution(* app.orm.mvc.dao.BookDaoImpl.insertBook(..))")
	public void afterInsert(JoinPoint jp) {
		System.out.println("\n After insertBook: "+jp.getSignature().getName());
	}
	
	@After("execution(* app.orm.mvc.dao.BookDaoImpl.modifyBook(..))")
	public void afterModify(JoinPoint jp) {
		System.out.println("\n After modifyBook: "+jp.getSignature().getName());
	}
	
	@AfterReturning(
			value = "execution(* app.orm.mvc.dao.BookDaoImpl.getOneBook(..))",
			returning = "result"
	)
	public void afterReturningGetOneBook(Object result) {
		System.out.println("After Returning get one book: Result = "+result);
	}
	
	@AfterThrowing(
			value = "execution(* app.orm.mvc.dao.BookDaoImpl.deleteOneBookById(..))",
			throwing = "result"
			)
	public void afterThrowingDeleteOneBook(Exception result) {
		System.out.println("After Thowing delete one book: Result = "+result.getMessage());
	}
	
	@Around("execution (* app.orm.mvc.dao.BookDaoImpl.getAllBooks(..))")
	public Object aroundGetAllBook(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("Around Before : getAllBooks");
		Object result = pjp.proceed();
		System.out.println("Around after : returned list size = "+((List<?>)result).size());
		return result;
	}
	
	@Around("execution (* app.orm.mvc.controller.*.*(..))")
	public Object logControllerMethods(ProceedingJoinPoint pjp) throws Throwable {
		
		MethodSignature signature = (MethodSignature) pjp.getSignature();
		String methodName = signature.getName();
		String className = signature.getDeclaringType().getSimpleName();
		
		System.out.println("----------------------------------------------------");
		System.out.println("Class : "+className);
		System.out.println("Method : "+methodName);
		
		
		Object[] args = pjp.getArgs();
		System.out.println("Arguements : "+Arrays.toString(args));
		
		Object result = pjp.proceed();
		
		System.out.println("Return Value : "+result);
		System.out.println("-----------------------------------------------------");
		
		return result;
	}
	
}
