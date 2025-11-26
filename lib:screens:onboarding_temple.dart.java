import 'package:flutter/material.dart';
import '../widgets/onboarding_template.dart';

class OnboardingTemple extends StatelessWidget {
  const OnboardingTemple({super.key});

    @override
    Widget build(BuildContext context) {
        return OnboardingTemplate(
                imagePath: "assets/onboarding_temple.png",
                title: "Discover the world",
                subtitle: "Explore culture, travel, and global stories.",
                backButton: TextButton(
                onPressed: () => Navigator.pushNamed(context, "/onCrypto"),
                child: const Text("Back"),
      ),
        bottomButton: ElevatedButton(
                onPressed: () => Navigator.pushNamed(context, "/onFood"),
                child: const Text("Next"),
      ),
    );
    }
}
