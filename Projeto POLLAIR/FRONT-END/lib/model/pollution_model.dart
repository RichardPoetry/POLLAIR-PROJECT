

class PollutionData {
  final String city;
  final String state;
  final String country;
  final int aqius;
  final String mainus;
  final int humidity;
  final int temperature;
  final int heatIndex;

  PollutionData({
    required this.city,
    required this.state,
    required this.country,
    required this.aqius,
    required this.mainus,
    required this.humidity,
    required this.temperature,
    required this.heatIndex,
  });

  factory PollutionData.fromJson(Map<String, dynamic> json) {
    final data = json['data'];
    final current = data['current'];
    return PollutionData(
      city: data['city'],
      state: data['state'],
      country: data['country'],
      aqius: current['pollution']['aqius'],
      mainus: current['pollution']['mainus'],
      humidity: current['weather']['hu'],
      temperature: current['weather']['tp'],
      heatIndex: current['weather']['heatIndex'],
    );
  }
}
