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

import play.api.libs.json.{JsError, JsNumber, JsString, JsSuccess, Json}
import uk.gov.hmrc.alcoholdutycontactpreferences.base.SpecBase

class AuditTypeSpec extends SpecBase {
  "AuditType must" - {
    "contain all values" in {
      AuditType.values mustBe Seq(
        AuditType.EmailBounced
      )
    }

    "serialise to json" in
      AuditType.values.foreach { value =>
        Json.toJson[AuditType](value) mustBe JsString(value.toString)
      }

    "deserialise from json" in
      AuditType.values.foreach { value =>
        JsString(value.toString).validate[AuditType] mustBe JsSuccess(value)
      }

    "return an error for an invalid value" in {
      JsString("Unknown").validate[AuditType] mustBe JsError("Invalid AuditType")
    }

    "return an error for a non-string value" in {
      JsNumber(1).validate[AuditType] mustBe JsError("Invalid AuditType")
    }
  }
}
