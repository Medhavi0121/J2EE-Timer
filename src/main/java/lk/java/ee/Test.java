package lk.java.ee;

import jakarta.annotation.Resource;
import jakarta.enterprise.concurrent.ManagedExecutorService;
import jakarta.servlet.AsyncContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(value = "/test", asyncSupported = true)
public class Test extends HttpServlet {

//    ExecutorService executor = Executors.newFixedThreadPool(10);  // JVM Managed pool

    @Resource
    private ManagedExecutorService executor;   // Container-managed thread pool

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        System.out.println(Thread.currentThread().getName());

        AsyncContext async = request.startAsync();

        async.setTimeout(30000);

        executor.submit(() -> {
            try {
                async.getResponse().getWriter().write("dddd");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        async.start(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName() + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {

                }
            }
            async.complete();
        });
        System.out.println("End : " + Thread.currentThread().getName());
    }
}