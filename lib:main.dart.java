import 'package:flutter/material.dart';
import 'screens/splash_screen.dart';
import 'screens/onboarding_crypto.dart';
import 'screens/onboarding_temple.dart';
import 'screens/onboarding_food.dart';
import 'screens/login_screen.dart';

void main() {
    runApp(const NewsApp());
}

class NewsApp extends StatelessWidget {
  const NewsApp({super.key});

    @override
    Widget build(BuildContext context) {
        return MaterialApp(
                debugShowCheckedModeBanner: false,
                initialRoute: "/splash",
                routes: {
            "/splash": (_) => const SplashScreen(),
                    "/onCrypto": (_) => const OnboardingCrypto(),
                    "/onTemple": (_) => const OnboardingTemple(),
                    "/onFood": (_) => const OnboardingFood(),
                    "/login": (_) => const LoginScreen(),
        },
    );
    }
}
