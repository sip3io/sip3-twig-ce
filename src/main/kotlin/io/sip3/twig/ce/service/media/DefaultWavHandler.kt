/*
 * Copyright 2018-2026 SIP3.IO, Corp.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.sip3.twig.ce.service.media

import io.sip3.twig.ce.domain.SessionRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component

@Component
class DefaultWavHandler : WavHandler {

    override fun wav(req: SessionRequest, mix: Boolean, accept: String?, response: HttpServletResponse) {
        throw UnsupportedOperationException("WAV export is not supported in CE version")
    }

    override fun dubbedWav(
        req: SessionRequest,
        source: String,
        mix: Boolean,
        accept: String?,
        response: HttpServletResponse
    ) {
        throw UnsupportedOperationException("WAV export is not supported in CE version")
    }
}
