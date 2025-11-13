import 'dart:convert';
import 'package:http/http.dart' as http;
import '../model/pollution_model.dart';

class ApiService {
  static const String baseUrl = "http://192.168.15.7:8080/pollution";

  Future<PollutionData?> fetchPollutionData(String city, String state, String country) async {
    final response = await http.get(
    Uri.parse(baseUrl).replace(queryParameters: {
      'city': city,
      'state': state,
      'country': country,
    }),
      headers: {'Content-Type': 'application/json'},
    );

    if (response.statusCode == 200) {
      return PollutionData.fromJson(json.decode(response.body));
    } else {
      throw Exception("Erro ao carregar dados");
    }
  }
}
