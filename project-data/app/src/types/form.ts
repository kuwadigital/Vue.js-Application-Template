export interface RadioBarData {
  label1: string
  label2: string
  text1: string
  text2: string
}

export interface FormHeaderData {
  count: string
  label: string
  text?: string
}

export interface StepperStep {
  title: string
}

export interface StepperOptions {
  headers: { title: string }[]
  prevText: string
  nextText: string
}

export interface CheckboxData {
  header?: string
  labels?: string[]
  label?: string
  tooltip?: string
}

export interface RadioButtonData {
  header?: string
  labels: string[]
  note?: string
  bold?: boolean
}

export interface ToggleData {
  label: string
  left: string
  right: string
  tooltip?: string
  simple?: boolean
  tooltipAlignment?: 'end' | 'mid'
}

export interface SliderData {
  label: string
  range: string[]
  tooltip?: string
}

export interface InputData {
  label?: string
  placeholder?: string
  type?: string
}

export interface RadioTabsData {
  label1: string
  label2: string
  tooltip?: string
}

export interface RadioAmountOption {
  label: string
  leftNote?: string
  amount: string
  rightNote?: string
  tooltip?: string
  tipp?: string
}

export interface RadioOptionsBarData {
  label: string
  items: string[]
}

export interface GreyWhiteBox {
  component: 'checkbox' | 'toggle' | 'slider'
  label: string
  range?: string[]
  left?: string
  right?: string
  tooltip?: string
  header?: string
  storeKey?: string
}

export interface VehicleBox {
  left: string[]
  right: string[]
  toggle?: ToggleData
}

export interface SecondSectionData {
  title: string
  text: string
  box1: VehicleBox
  box2: VehicleBox
  input1: string
  input2: string
  slider: SliderData
}

export interface FirstSectionData {
  input1: string
  input2: string
  input3: string
  input4: string
  input5: string
  input6: string
}

export interface Step1Data {
  radioBar: RadioBarData
  formHeader: FormHeaderData
  checkbox1: {
    label1: string
    label2: string
    label3: string
  }
  radioButton: RadioButtonData
  toggle: ToggleData
  checkbox2: {
    header: string
    label1: string
    label2: string
  }
  inputBox: InputData
}

export interface Step2Data {
  radioBar: RadioBarData
  formHeader: FormHeaderData
  tabs: RadioTabsData
  firstSection: FirstSectionData
  secondSection: SecondSectionData
}

export interface Step3Data {
  radioOptionsBar: RadioOptionsBarData
  formHeader: FormHeaderData
  radioOptions: RadioAmountOption[]
  greyWhiteBoxes: GreyWhiteBox[]
}

export interface FormSchema {
  header: string
  money: string
  stepper: {
    steps: StepperStep[]
  }
  step1: Step1Data
  step2: Step2Data
  step3: Step3Data
  formButtons: {
    back: string
    next: string
  }
}
