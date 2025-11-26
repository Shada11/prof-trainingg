import 'package:flutter/material.dart';
import '../widgets/onboarding_template.dart';

class OnboardingCrypto extends StatelessWidget {
  const OnboardingCrypto({super.key});

    @override
    Widget build(BuildContext context) {
        return OnboardingTemplate(
                imagePath: "assets/onboarding_crypto.png",
                title: "Stay updated on crypto",
                subtitle: "Track stories, market moves, and industry updates.",
                bottomButton: ElevatedButton(
                onPressed: () => Navigator.pushNamed(context, "/onTemple"),
                child: const Text("Next"),
      ),
    );
    }
}
