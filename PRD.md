# FishCast - Smart Fishing Weather Companion

Version: 1.0
Platform: Android
Framework: Kotlin + Jetpack Compose
Development Time: 4 Days

---

# 1. Project Overview

FishCast is an Android application designed to help marine fishermen understand environmental conditions before fishing.

The application combines weather and marine data from public APIs and presents it in a simple dashboard.

The goal is NOT to guarantee fish catches, but to provide fishing condition insights based on environmental parameters.

---

# 2. Main Objective

Create a modern Android application that demonstrates:

- Jetpack Compose UI implementation
- API integration
- Card-based information display
- Multi-language support
- Dark/Light theme support
- Responsive UI

---

# 3. Development Constraints

IMPORTANT:

This project must be completed within 4 days.

Prioritize:
1. Stable functionality
2. Attractive UI
3. Clean architecture

Avoid unnecessary complexity.

DO NOT implement:
- User authentication
- Social features
- Online database
- AI prediction model
- Complex maps
- Payment system
- Community features

---

# 4. Tech Stack

Required:

Language:
- Kotlin

UI:
- Jetpack Compose
- Material 3

Architecture:
- MVVM

Networking:
- Retrofit
- Kotlin Coroutines

API:
- Open-Meteo Weather API
- Open-Meteo Marine API

Local Data:
- JSON assets

Optional:
- Room Database

---

# 5. Application Concept

Application Name:

FishCast

Tagline:

"Smart Fishing Condition Assistant"

---

# 6. User Flow

Splash Screen

↓

Home Dashboard

↓

Weather Detail

↓

Fish Recommendation

↓

Fish Encyclopedia

↓

Settings

---

# 7. Required Features

## 7.1 Dashboard

The main screen must display:

- Fishing Score
- Weather condition
- Temperature
- Wind speed
- Wind direction
- Wave height
- Sea temperature


Example:

Fishing Score

85/100

GOOD CONDITION


Weather:
Sunny

Temperature:
28°C


Wind:
12 km/h


Wave:
0.6 m


Sea Temperature:
28°C


---

# 7.2 Fishing Score System

Create a simple rule-based scoring system.

NOT AI.

Formula example:

Wind:
<15 km/h = +30

Wave:
<1 meter = +30

Weather:
Clear = +20

Temperature:
25-30°C = +20


Output:

90-100:
Excellent

70-89:
Good

Below 70:
Poor

---

# 7.3 Fish Recommendation

Use local JSON data.

Do NOT claim real prediction.

Feature description:

"Recommended fish based on location characteristics and fishing conditions."

Example:

Fish:
Red Snapper

Information:
- Habitat
- Depth
- Best Time
- Recommended Bait

---

# 7.4 Fish Encyclopedia

Display fish information using Card components.

Each card contains:

- Fish image
- Name
- Habitat
- Depth
- Description


Requirements:

Use LazyColumn.

---

# 7.5 Multi Language

Required languages:

Indonesia:
id

English:
en


All UI text must support localization.

Use:

strings.xml

---

# 7.6 Theme

Required:

Light Mode

Dark Mode


Use Material 3 Theme system.

---

# 8. UI Guidelines

Design Style:

Modern Ocean Theme


Color Palette:

Primary:
#0077B6

Secondary:
#00B4D8

Background:
#F5FAFC


Dark:

#001F3F


Design principles:

- Clean
- Modern
- Minimal
- Card-based layout
- Good spacing


Avoid:

- Old Android XML style
- Excessive buttons
- Cluttered layouts

---

# 9. Required Screens


## SplashScreen

Contains:

- FishCast logo
- Simple animation


---

## HomeScreen

Contains:

- Header location
- Fishing score card
- Weather card
- Marine condition card
- Recommended fish preview


---

## FishDetailScreen

Contains:

- Large image
- Description
- Habitat
- Fishing information


---

## SettingsScreen

Contains:

- Language switch
- Theme switch


---

# 10. API Rules

API calls must:

- Use Retrofit
- Use Repository pattern
- Handle loading state
- Handle error state


Never:

- Hardcode API response
- Crash when internet unavailable


---

# 11. Code Quality Rules

Follow:

- Clean architecture
- Meaningful naming
- Separation of UI and Logic

Package structure:

com.fishcast

├── data

├── domain

├── repository

├── ui

├── model

├── utils


---

# 12. AI Coding Rules

Before creating any code:

1. Read this PRD.
2. Follow the existing architecture.
3. Do not add features outside this document.
4. Ask before adding major features.
5. Prefer simple working solutions.

Priority:

Functionality > Complexity

UI Quality > Number of Features


---

# 13. Final Checklist

Before submission:

[ ] Jetpack Compose implemented

[ ] API works

[ ] Dashboard completed

[ ] Card UI completed

[ ] Dark mode works

[ ] Multi language works

[ ] Rotation does not break layout

[ ] README created

[ ] GitHub repository ready


---

# End of PRD
