# Vue.js Application Template

A production-ready, Vue.js template that serves as both a working application and a comprehensive learning reference for modern Vue.js development.

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Vue.js | 3.5.x | Composition API, `<script setup>`, defineModel |
| TypeScript | 5.7.x | Type safety across the entire codebase |
| Vite | 7.x | Build tool, dev server with HMR |
| Pinia | 3.x | State management (3 stores) |
| ESLint | 9.x | Flat config with Vue + TypeScript rules |
| Prettier | 3.x | Code formatting |
| Vitest | 4.x | Unit testing framework |
| Docker | Node 22 | Containerized development |

## Vue.js Concepts Demonstrated

This template intentionally showcases **every major Vue.js concept** a senior developer should master. Each feature is annotated with comments explaining the concept.

### Reactivity System
| Concept | Location | Description |
|---|---|---|
| `ref()` | `stores/form.ts` | Primitive reactive state |
| `reactive()` | `stores/form.ts` | Deep reactive objects (form data) |
| `computed()` | `stores/form.ts` | Cached derived state (progress, stepSummary) |
| `watch()` | `stores/theme.ts`, `DriverStep.vue` | Side effects on state change |
| `watchEffect()` | `stores/form.ts` | Auto-tracking reactive dependencies |
| `storeToRefs()` | `DriverStep.vue`, `TariffStep.vue` | Destructuring store state without losing reactivity |

### Component Patterns
| Concept | Location | Description |
|---|---|---|
| `<script setup>` | All `.vue` files | Compile-time syntactic sugar for Composition API |
| `defineProps()` | All components | Type-safe prop declarations |
| `defineModel()` | `InputField`, `ToggleSwitch`, `RadioGroup`, `RangeSlider`, `CheckboxGroup` | Simplified two-way binding (Vue 3.4+) |
| `defineEmits()` | UI components | Type-safe event declarations |
| `withDefaults()` | `ToggleSwitch`, `RadioGroup` | Default values for typed props |

### Built-in Components
| Concept | Location | Description |
|---|---|---|
| `<Transition>` | `StepperWizard.vue`, `ThemeToggle.vue` | Enter/leave animations |
| `<TransitionGroup>` | `NotificationToast.vue` | Animated list rendering |
| `<KeepAlive>` | `StepperWizard.vue` | Caches form steps to preserve state |
| `<Teleport>` | `NotificationToast.vue` | Renders outside component tree (into `<body>`) |
| `<Suspense>` | — | Async component loading with fallback |
| Dynamic `<component :is>` | `TariffStep.vue` | Runtime component switching |

### State Management (Pinia)
| Store | File | Purpose |
|---|---|---|
| `useFormStore` | `stores/form.ts` | Form data, navigation, validation, persistence, store composition |
| `useThemeStore` | `stores/theme.ts` | Dark/light mode with OS detection and localStorage |
| `useNotificationStore` | `stores/notifications.ts` | Toast notifications with auto-dismiss |

### Composables
| Composable | File | Concepts |
|---|---|---|
| `useDevice()` | `composables/useDevice.ts` | Reactive viewport detection, resize listener cleanup |
| `useFormSchema()` | `composables/useFormSchema.ts` | Async data fetching, loading/error states |
| `useFormValidation()` | `composables/useFormValidation.ts` | Rule-based validation, reactive error tracking |
| `useLocalStorage()` | `composables/useLocalStorage.ts` | Reactive localStorage sync with deep watching |
| `useDebounce()` | `composables/useDebounce.ts` | Watch cleanup pattern, delayed reactivity |

### Custom Directives
| Directive | File | Description |
|---|---|---|
| `v-focus` | `directives/vFocus.ts` | Auto-focuses element on mount |
| `v-click-outside` | `directives/vClickOutside.ts` | Detects clicks outside element, cleanup lifecycle |

### Advanced Patterns
| Pattern | Location | Description |
|---|---|---|
| Plugin system | `plugins/directives.ts` | `app.use()` plugin with `install()` function |
| Error Boundary | `ErrorBoundary.vue` | `onErrorCaptured()` for graceful error handling |
| `provide()` / `inject()` | `App.vue` | Dependency injection across component tree |
| `markRaw()` | `TariffStep.vue` | Skip reactivity for static component refs |
| Auto-save | `stores/form.ts` | `watch()` with `{ deep: true }` for localStorage sync |
| Store composition | `stores/form.ts` | One store using another (notifications from form) |

## Project Structure

```
src/
├── main.ts                           # App bootstrap, plugin registration
├── App.vue                           # Root: ErrorBoundary, Suspense, provide/inject
├── assets/
│   └── main.css                      # Design tokens, dark mode, transitions
├── types/
│   ├── form.ts                       # Form schema TypeScript interfaces
│   └── notifications.ts              # Notification system types
├── composables/                      # Reusable stateful logic
│   ├── useDevice.ts                  # Viewport detection
│   ├── useFormSchema.ts              # Schema fetching
│   ├── useFormValidation.ts          # Validation rules engine
│   ├── useLocalStorage.ts            # Reactive localStorage
│   └── useDebounce.ts                # Value debouncing
├── stores/                           # Pinia state management
│   ├── form.ts                       # Form data + navigation + persistence
│   ├── theme.ts                      # Dark/light mode
│   └── notifications.ts             # Toast notification queue
├── directives/                       # Custom Vue directives
│   ├── vFocus.ts                     # Auto-focus on mount
│   └── vClickOutside.ts             # Click outside detection
├── plugins/
│   └── directives.ts                 # Directive registration plugin
└── components/
    ├── layout/
    │   ├── AppHeader.vue             # Header with progress bar
    │   ├── SocialIcons.vue           # Fixed sidebar (desktop)
    │   └── NotificationToast.vue     # Teleport + TransitionGroup
    ├── ui/                           # Reusable UI primitives
    │   ├── InputField.vue            # defineModel, v-focus, validation
    │   ├── CheckboxGroup.vue         # defineModel with array
    │   ├── CheckboxToggle.vue        # Conditional field reveal
    │   ├── RadioGroup.vue            # defineModel, withDefaults
    │   ├── RadioBar.vue              # Radio option bar
    │   ├── RadioTabs.vue             # Tab-style toggle
    │   ├── RadioAmountBar.vue        # Pricing options
    │   ├── OptionsBar.vue            # Pill-style tags
    │   ├── ToggleSwitch.vue          # defineModel, CSS toggle
    │   ├── RangeSlider.vue           # defineModel, range input
    │   ├── HorizontalDivider.vue     # Configurable divider
    │   ├── TooltipIcon.vue           # CSS-only tooltip
    │   ├── StepperWizard.vue         # KeepAlive, Transition, Pinia
    │   ├── ThemeToggle.vue           # Dark mode switch
    │   └── ErrorBoundary.vue         # onErrorCaptured
    └── form/
        ├── FormWizard.vue            # Form orchestrator
        ├── FormStepHeader.vue        # Step header with counter
        └── steps/
            ├── DriverStep.vue        # Validation, storeToRefs, watch
            ├── VehicleStep.vue       # Section switching
            ├── VehicleListSection.vue
            ├── VehicleDetailsSection.vue
            └── TariffStep.vue        # Dynamic components, markRaw
```

## Getting Started

### Local Development (without Docker)

Requires Node.js 20.19+ or 22+.

```bash
cd project-data/app
npm install
npm run dev
```

Open `http://localhost:8080` in your browser.

### Docker Development (recommended)

No local Node.js required. Everything runs inside the container.

```bash
make app-build-start
```

Or manually:

```bash
docker run --rm -p 5173:5173 \
  -v "$(pwd)/project-data/app:/app" -w /app \
  node:22-slim sh -c "npm install && npx vite --host 0.0.0.0"
```

Open `http://localhost:5173`.

### Available Commands

| Command | Description |
|---|---|
| `npm run dev` | Vite dev server with HMR |
| `npm run build` | Type-check + production build |
| `npm run preview` | Preview production build |
| `npm run type-check` | TypeScript validation |
| `npm run lint` | ESLint with auto-fix |
| `npm run format` | Prettier formatting |
| `npm run test` | Vitest in watch mode |
| `npm run test:run` | Single test run |

### Docker Commands (Makefile)

| Command | Description |
|---|---|
| `make app-build-start` | Build containers + install deps |
| `make app-restart` | Restart all containers |
| `make app-logs` | Stream Node.js container logs |
| `make app-codestyle` | Run ESLint inside container |
| `make app-unittest` | Run tests inside container |
| `make app-shell` | Shell into Node.js container |
| `make app-build-package-prod` | Production build in container |

## Features

### Dark Mode
Toggle between light and dark themes. Preference is persisted in localStorage and respects the OS `prefers-color-scheme` setting on first visit.

### Form State Persistence
Form data is automatically saved to localStorage as you type (via Pinia `watch()` with `{ deep: true }`). Refreshing the page restores your progress.

### Toast Notifications
Non-intrusive notifications rendered via `<Teleport to="body">` with `<TransitionGroup>` animations and auto-dismiss.

### Form Validation
Field-level validation using a composable with configurable rules (`required`, `minLength`, `postalCode`, etc.).

### Progress Tracking
A header progress bar shows overall form completion percentage, computed reactively from the Pinia store.

## Configuration

Replace all `YOUR-*` placeholders before deploying. See [CONFIGURATION.md](CONFIGURATION.md) for the complete list.

## Author

**Vermont Nandjou**
Email: kuwadigital2020@gmail.com

## License

Private — All rights reserved.
