import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'dart:math';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  static const MethodChannel _channel = MethodChannel('com.example.app/activity_practice');

  String _statusMessage = 'Ready to launch Native Test Activity';

  String _currentUserToken = 'TOKEN_${Random().nextInt(99999)}';
  String _currentUsername = 'User_${Random().nextInt(100)}';

  @override
  void initState() {
    super.initState();
    _channel.setMethodCallHandler(_nativeMethodHandler);
  }

  Future<void> _nativeMethodHandler(MethodCall call) async {
    if (call.method == 'onUnityActivityFinished') {
      _generateNewDynamicData();
      setState(() {
        _statusMessage = 'Native Activity Finished:\n${call.arguments}';
      });
    }
  }

  void _generateNewDynamicData() {
    _currentUserToken = 'TOKEN_${Random().nextInt(99999)}';
    _currentUsername = 'User_${Random().nextInt(100)}';
  }

  Future<void> _launchNativeActivity() async {
    setState(() {
      _statusMessage = 'Launching Native Activity with:\nToken: $_currentUserToken\nUser: $_currentUsername';
    });

    try {
      final bool? success = await _channel.invokeMethod(
        'launchUnityHost',
        <String, dynamic>{
          'token': _currentUserToken,
          'username': _currentUsername,
        },
      );
      if (success != true) {
        setState(() {
          _statusMessage = 'Launch command failed.';
        });
      }
    } on PlatformException catch (e) {
      setState(() {
        _statusMessage = "Failed to launch: '${e.message}'.";
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Flutter Host')),
      body: Center(
        child: Padding(
          padding: const EdgeInsets.all(16.0),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: <Widget>[
              const Text(
                'Current Data to Send:',
                style: TextStyle(fontSize: 14, fontWeight: FontWeight.bold),
              ),
              Text(
                'Token: $_currentUserToken\nUsername: $_currentUsername',
                textAlign: TextAlign.center,
                style: const TextStyle(fontSize: 16, color: Colors.blueAccent),
              ),
              const SizedBox(height: 20),
              Text(
                _statusMessage,
                textAlign: TextAlign.center,
                style: const TextStyle(fontSize: 16),
              ),
              const SizedBox(height: 50),
              ElevatedButton(
                onPressed: _launchNativeActivity,
                child: const Text('Go to Native Test Activity (Simulating Unity)'),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
