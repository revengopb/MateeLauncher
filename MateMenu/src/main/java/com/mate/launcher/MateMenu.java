package com.mate.launcher;

import java.lang.instrument.Instrumentation;
import java.lang.instrument.ClassFileTransformer;
import java.security.ProtectionDomain;

public final class MateMenu {

    private MateMenu() {
    }

    public static void premain(String agentArgs, Instrumentation instrumentation) {
        System.out.println("[MateLauncher] MateMenu Agent Loaded");

        instrumentation.addTransformer(new MateMenuTransformer(), false);
    }

    private static final class MateMenuTransformer implements ClassFileTransformer {

        @Override
        public byte[] transform(
                ClassLoader loader,
                String className,
                Class<?> classBeingRedefined,
                ProtectionDomain protectionDomain,
                byte[] classfileBuffer
        ) {
            if (className == null || classfileBuffer == null) {
                return null;
            }

            if (className.contains("TitleScreen")
                    || className.contains("MainMenuScreen")) {
                System.out.println(
                        "[MateLauncher] Minecraft menu class detected: " + className
                );
            }

            return null;
        }
    }
}
