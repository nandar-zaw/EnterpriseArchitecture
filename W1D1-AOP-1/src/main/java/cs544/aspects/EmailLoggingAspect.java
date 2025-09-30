package cs544.aspects;

import cs544.EmailSender;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Date;

@Aspect
@Component
public class EmailLoggingAspect {

    @After("execution(* cs544.EmailSender.sendEmail(..))")
    public void logEmailSent(JoinPoint jp) {
//        System.out.println("Call to: " + jp.getSignature().getName());
        System.out.println(new Date() + " method = sendMail" + " address="+jp.getArgs()[0] + " message="+jp.getArgs()[1] + " outgoing mail server = " + ((EmailSender) jp.getTarget()).getOutgoingMailServer());
    }
}
