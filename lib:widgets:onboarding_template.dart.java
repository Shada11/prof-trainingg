iimport 'package:flutter/material.dart';

class OnboardingTemplate extends StatelessWidget {
    final String imagePath;
    final String title;
    final String subtitle;
    final Widget bottomButton;
    final Widget? backButton;

  const OnboardingTemplate({
        super.key,
                required this.imagePath,
                required this.title,
                required this.subtitle,
                required this.bottomButton,
                this.backButton,
    });

    @override
    Widget build(BuildContext context) {
        return Scaffold(
                backgroundColor: Colors.white,
                body: Column(
                children: [
        Expanded(
                child: Image.asset(
                imagePath,
                width: double.infinity,
                height: double.infinity,
                fit: BoxFit.cover,
            ),
          ),
        Padding(
                padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 22),
        child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
        Text(
                title,
                style: const TextStyle(
                fontSize: 22,
                fontWeight: FontWeight.w700,
                color: Colors.black,
                  ),
                ),
                const SizedBox(height: 10),
        Text(
                subtitle,
                style: const TextStyle(
                fontSize: 14,
                color: Colors.black54,
                  ),
                ),
                const SizedBox(height: 20),
        Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
        backButton ?? const SizedBox(),
                bottomButton,
                  ],
                ),
              ],
            ),
          ),
        ],
      ),
    );
    }
}
