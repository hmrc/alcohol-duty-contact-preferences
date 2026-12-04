/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.alcoholdutycontactpreferences.models.audit

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

enum AuditType:
  case EmailBounced

object AuditType {
  implicit val format: Format[AuditType] = new Format[AuditType] {
    def reads(json: JsValue): JsResult[AuditType] = json match {
      case JsString("EmailBounced") => JsSuccess(EmailBounced)
      case _                        => JsError("Invalid AuditType")
    }

    def writes(auditType: AuditType): JsValue = JsString(auditType.toString)
  }
}
