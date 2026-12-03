package com.hanung.handson.p11

import kotlin.time.TimeSource

interface ClockProvider : TimeSource

class RealClockProvider : ClockProvider, TimeSource by TimeSource.Monotonic
