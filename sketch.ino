const int LED_PIN = 8;
const int BUTTON_PIN = 2;

bool ledState = false;
int lastReading = HIGH;
int stableState = HIGH;

unsigned long lastChangeTime = 0;

void setup() {
  pinMode(LED_PIN, OUTPUT);
  pinMode(BUTTON_PIN, INPUT_PULLUP);

  Serial.begin(9600);
  Serial.println("BUTTON TEST READY");

  digitalWrite(LED_PIN, LOW);
}

void loop() {
  int reading = digitalRead(BUTTON_PIN);

  if (reading != lastReading) {
    lastChangeTime = millis();
    lastReading = reading;
  }

  if (millis() - lastChangeTime > 40) {
    if (reading != stableState) {
      stableState = reading;

      if (stableState == LOW) {
        ledState = !ledState;

        digitalWrite(LED_PIN, ledState ? HIGH : LOW);

        if (ledState) {
          Serial.println("BUTTON PRESSED - LED ON");
        } else {
          Serial.println("BUTTON PRESSED - LED OFF");
        }
      }
    }
  }
}
