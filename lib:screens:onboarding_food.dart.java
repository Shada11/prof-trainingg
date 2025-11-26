import 'package:flutter/material.dart';
import '../widgets/onboarding_template.dart';

class OnboardingFood extends StatelessWidget {
  const OnboardingFood({super.key});

    @override
    Widget build(BuildContext context) {
        return OnboardingTemplate(
                imagePath: "assets/onboarding_food.png",
                title: "Learn from daily stories",
                subtitle: "Follow lifestyle, health, and community updates.",
                backButton: TextButton(
                onPressed: () => Navigator.pushNamed(context, "/onTemple"),
                child: const Text("Back"),
      ),
        bottomButton: ElevatedButton(
                onPressed: () => Navigator.pushNamed(context, "/login"),
                child: const Text("Get Started"),
      ),
    );
    }
}
