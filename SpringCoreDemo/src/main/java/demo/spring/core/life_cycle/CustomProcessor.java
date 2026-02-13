package demo.spring.core.life_cycle;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class CustomProcessor implements BeanPostProcessor{

	@Override
	public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("--------------------------------------------------postProcessAfterInitialization");
		return bean;
	}

	@Override
	public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("--------------------------------------------------postProcessBeforeInitialization");
		return bean;
	}
	
}
