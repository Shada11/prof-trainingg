import 'package:flutter/material.dart';

class SplashScreen extends StatelessWidget {
  const SplashScreen({super.key});

    @override
    Widget build(BuildContext context) {
        Future.delayed(const Duration(seconds: 2), () {
            Navigator.pushReplacementNamed(context, "/onCrypto");
        });

        return const Scaffold(
                backgroundColor: Colors.white,
                body: Center(
                child: Text(
                "KaBar",
                style: TextStyle(
                fontSize: 42,
                fontWeight: FontWeight.w800,
                color: Color(0xFF0066FF),
          ),
        ),
      ),
    );
    }
}
