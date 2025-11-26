import 'package:flutter/material.dart';

class LoginScreen extends StatelessWidget {
  const LoginScreen({super.key});

    @override
    Widget build(BuildContext context) {
        return Scaffold(
                backgroundColor: Colors.white,
                body: SingleChildScrollView(
                padding: const EdgeInsets.all(24),
                child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
            const SizedBox(height: 80),
            const Text(
                "Hello\nAgain!",
                style: TextStyle(
                fontSize: 36,
                fontWeight: FontWeight.w800,
              ),
            ),
            const SizedBox(height: 30),
        TextField(
                decoration: InputDecoration(
                labelText: "Username",
                border: OutlineInputBorder(),
              ),
            ),
            const SizedBox(height: 20),
        TextField(
                obscureText: true,
                decoration: const InputDecoration(
                labelText: "Password",
                border: OutlineInputBorder(),
              ),
            ),
            const SizedBox(height: 10),
        Row(
                children: [
        Checkbox(value: false, onChanged: (_) {}),
                const Text("Remember me"),
                const Spacer(),
                TextButton(
                        onPressed: () {},
        child: const Text("Forgot password?"),
                ),
              ],
            ),
            const SizedBox(height: 10),
        SizedBox(
                width: double.infinity,
                child: ElevatedButton(
                onPressed: () {},
        child: const Text("Login"),
              ),
            ),
            const SizedBox(height: 20),
        Center(child: Text("Or continue with")),
            const SizedBox(height: 15),
        Row(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
        IconButton(
                onPressed: () {},
        icon: const Icon(Icons.facebook, size: 32)),
                const SizedBox(width: 20),
        IconButton(
                onPressed: () {},
        icon: const Icon(Icons.g_mobiledata, size: 42)),
              ],
            ),
            const SizedBox(height: 20),
        Center(
                child: TextButton(
                onPressed: () {},
        child: const Text("Don't have an account? Sign up"),
              ),
            )
          ],
        ),
      ),
    );
    }
}
