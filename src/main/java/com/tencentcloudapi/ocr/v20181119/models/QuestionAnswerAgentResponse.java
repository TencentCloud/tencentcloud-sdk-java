/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QuestionAnswerAgentResponse extends SSEResponseModel {

    /**
    * <p>事件类型</p><p>枚举值：</p><ul><li>Progress： 处理</li><li>ImagePreprocess： 图像切边增强</li><li>QuestionMarking： 试题批改</li></ul>
    */
    @SerializedName("EventType")
    @Expose
    private String EventType;

    /**
    * <p>从 0 递增，用于判断丢帧 / 乱序</p><p>枚举值：</p><ul><li>1： 事件处理顺序1</li><li>2： 事件处理顺序2</li></ul>
    */
    @SerializedName("EventIndex")
    @Expose
    private String EventIndex;

    /**
    * <p>标记当前处理的子阶段</p><p>枚举值：</p><ul><li>ImagePreprocess： 图像切题增强</li><li>Grading： 试题批改</li></ul>
    */
    @SerializedName("Stage")
    @Expose
    private String Stage;

    /**
    * <p>任务状态</p><p>枚举值：</p><ul><li>Start： 开始</li><li>Complete： 完成</li><li>End： 结束</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>耗时(ms)</p><p>枚举值：</p><ul><li>852： 耗时852ms</li></ul>
    */
    @SerializedName("DurationMs")
    @Expose
    private String DurationMs;

    /**
    * <p>图片/PDF的 Url 地址。</p><p>枚举值：</p><ul><li>https://ocr-demo-1254418846.cos.ap-guangzhou.myqcloud.com/general/GeneralAccurateOCR/GeneralAccurateOCR1.jpg： 图片/PDF的 Url 地址</li></ul>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>方法名称</p><p>枚举值：</p><ul><li>CropEnhance： 图像切边增强</li></ul>
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * <p>预处理后图片宽度</p>
    */
    @SerializedName("Width")
    @Expose
    private String Width;

    /**
    * <p>预处理后图片高度</p>
    */
    @SerializedName("Height")
    @Expose
    private String Height;

    /**
    * <p>输入图片宽度</p>
    */
    @SerializedName("OrgWidth")
    @Expose
    private String OrgWidth;

    /**
    * <p>输入图片高度</p>
    */
    @SerializedName("OrgHeight")
    @Expose
    private String OrgHeight;

    /**
    * <p>旋转角度</p>
    */
    @SerializedName("Angle")
    @Expose
    private String Angle;

    /**
    * <p>是否成功执行</p><p>枚举值：</p><ul><li>true： 成功</li></ul>
    */
    @SerializedName("Succeeded")
    @Expose
    private String Succeeded;

    /**
    * <p>切题详情</p>
    */
    @SerializedName("QuestionInfo")
    @Expose
    private QuestionInfo QuestionInfo;

    /**
    * <p>时间戳（毫秒，UTC）</p><p>枚举值：</p><ul><li>1796283137005： 北京时间（UTC+8）：<strong>2026‑11‑02 11:32:17</strong></li></ul>
    */
    @SerializedName("Timestamp")
    @Expose
    private String Timestamp;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>事件类型</p><p>枚举值：</p><ul><li>Progress： 处理</li><li>ImagePreprocess： 图像切边增强</li><li>QuestionMarking： 试题批改</li></ul> 
     * @return EventType <p>事件类型</p><p>枚举值：</p><ul><li>Progress： 处理</li><li>ImagePreprocess： 图像切边增强</li><li>QuestionMarking： 试题批改</li></ul>
     */
    public String getEventType() {
        return this.EventType;
    }

    /**
     * Set <p>事件类型</p><p>枚举值：</p><ul><li>Progress： 处理</li><li>ImagePreprocess： 图像切边增强</li><li>QuestionMarking： 试题批改</li></ul>
     * @param EventType <p>事件类型</p><p>枚举值：</p><ul><li>Progress： 处理</li><li>ImagePreprocess： 图像切边增强</li><li>QuestionMarking： 试题批改</li></ul>
     */
    public void setEventType(String EventType) {
        this.EventType = EventType;
    }

    /**
     * Get <p>从 0 递增，用于判断丢帧 / 乱序</p><p>枚举值：</p><ul><li>1： 事件处理顺序1</li><li>2： 事件处理顺序2</li></ul> 
     * @return EventIndex <p>从 0 递增，用于判断丢帧 / 乱序</p><p>枚举值：</p><ul><li>1： 事件处理顺序1</li><li>2： 事件处理顺序2</li></ul>
     */
    public String getEventIndex() {
        return this.EventIndex;
    }

    /**
     * Set <p>从 0 递增，用于判断丢帧 / 乱序</p><p>枚举值：</p><ul><li>1： 事件处理顺序1</li><li>2： 事件处理顺序2</li></ul>
     * @param EventIndex <p>从 0 递增，用于判断丢帧 / 乱序</p><p>枚举值：</p><ul><li>1： 事件处理顺序1</li><li>2： 事件处理顺序2</li></ul>
     */
    public void setEventIndex(String EventIndex) {
        this.EventIndex = EventIndex;
    }

    /**
     * Get <p>标记当前处理的子阶段</p><p>枚举值：</p><ul><li>ImagePreprocess： 图像切题增强</li><li>Grading： 试题批改</li></ul> 
     * @return Stage <p>标记当前处理的子阶段</p><p>枚举值：</p><ul><li>ImagePreprocess： 图像切题增强</li><li>Grading： 试题批改</li></ul>
     */
    public String getStage() {
        return this.Stage;
    }

    /**
     * Set <p>标记当前处理的子阶段</p><p>枚举值：</p><ul><li>ImagePreprocess： 图像切题增强</li><li>Grading： 试题批改</li></ul>
     * @param Stage <p>标记当前处理的子阶段</p><p>枚举值：</p><ul><li>ImagePreprocess： 图像切题增强</li><li>Grading： 试题批改</li></ul>
     */
    public void setStage(String Stage) {
        this.Stage = Stage;
    }

    /**
     * Get <p>任务状态</p><p>枚举值：</p><ul><li>Start： 开始</li><li>Complete： 完成</li><li>End： 结束</li></ul> 
     * @return Status <p>任务状态</p><p>枚举值：</p><ul><li>Start： 开始</li><li>Complete： 完成</li><li>End： 结束</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>任务状态</p><p>枚举值：</p><ul><li>Start： 开始</li><li>Complete： 完成</li><li>End： 结束</li></ul>
     * @param Status <p>任务状态</p><p>枚举值：</p><ul><li>Start： 开始</li><li>Complete： 完成</li><li>End： 结束</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>耗时(ms)</p><p>枚举值：</p><ul><li>852： 耗时852ms</li></ul> 
     * @return DurationMs <p>耗时(ms)</p><p>枚举值：</p><ul><li>852： 耗时852ms</li></ul>
     */
    public String getDurationMs() {
        return this.DurationMs;
    }

    /**
     * Set <p>耗时(ms)</p><p>枚举值：</p><ul><li>852： 耗时852ms</li></ul>
     * @param DurationMs <p>耗时(ms)</p><p>枚举值：</p><ul><li>852： 耗时852ms</li></ul>
     */
    public void setDurationMs(String DurationMs) {
        this.DurationMs = DurationMs;
    }

    /**
     * Get <p>图片/PDF的 Url 地址。</p><p>枚举值：</p><ul><li>https://ocr-demo-1254418846.cos.ap-guangzhou.myqcloud.com/general/GeneralAccurateOCR/GeneralAccurateOCR1.jpg： 图片/PDF的 Url 地址</li></ul> 
     * @return ImageUrl <p>图片/PDF的 Url 地址。</p><p>枚举值：</p><ul><li>https://ocr-demo-1254418846.cos.ap-guangzhou.myqcloud.com/general/GeneralAccurateOCR/GeneralAccurateOCR1.jpg： 图片/PDF的 Url 地址</li></ul>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>图片/PDF的 Url 地址。</p><p>枚举值：</p><ul><li>https://ocr-demo-1254418846.cos.ap-guangzhou.myqcloud.com/general/GeneralAccurateOCR/GeneralAccurateOCR1.jpg： 图片/PDF的 Url 地址</li></ul>
     * @param ImageUrl <p>图片/PDF的 Url 地址。</p><p>枚举值：</p><ul><li>https://ocr-demo-1254418846.cos.ap-guangzhou.myqcloud.com/general/GeneralAccurateOCR/GeneralAccurateOCR1.jpg： 图片/PDF的 Url 地址</li></ul>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>方法名称</p><p>枚举值：</p><ul><li>CropEnhance： 图像切边增强</li></ul> 
     * @return Method <p>方法名称</p><p>枚举值：</p><ul><li>CropEnhance： 图像切边增强</li></ul>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>方法名称</p><p>枚举值：</p><ul><li>CropEnhance： 图像切边增强</li></ul>
     * @param Method <p>方法名称</p><p>枚举值：</p><ul><li>CropEnhance： 图像切边增强</li></ul>
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get <p>预处理后图片宽度</p> 
     * @return Width <p>预处理后图片宽度</p>
     */
    public String getWidth() {
        return this.Width;
    }

    /**
     * Set <p>预处理后图片宽度</p>
     * @param Width <p>预处理后图片宽度</p>
     */
    public void setWidth(String Width) {
        this.Width = Width;
    }

    /**
     * Get <p>预处理后图片高度</p> 
     * @return Height <p>预处理后图片高度</p>
     */
    public String getHeight() {
        return this.Height;
    }

    /**
     * Set <p>预处理后图片高度</p>
     * @param Height <p>预处理后图片高度</p>
     */
    public void setHeight(String Height) {
        this.Height = Height;
    }

    /**
     * Get <p>输入图片宽度</p> 
     * @return OrgWidth <p>输入图片宽度</p>
     */
    public String getOrgWidth() {
        return this.OrgWidth;
    }

    /**
     * Set <p>输入图片宽度</p>
     * @param OrgWidth <p>输入图片宽度</p>
     */
    public void setOrgWidth(String OrgWidth) {
        this.OrgWidth = OrgWidth;
    }

    /**
     * Get <p>输入图片高度</p> 
     * @return OrgHeight <p>输入图片高度</p>
     */
    public String getOrgHeight() {
        return this.OrgHeight;
    }

    /**
     * Set <p>输入图片高度</p>
     * @param OrgHeight <p>输入图片高度</p>
     */
    public void setOrgHeight(String OrgHeight) {
        this.OrgHeight = OrgHeight;
    }

    /**
     * Get <p>旋转角度</p> 
     * @return Angle <p>旋转角度</p>
     */
    public String getAngle() {
        return this.Angle;
    }

    /**
     * Set <p>旋转角度</p>
     * @param Angle <p>旋转角度</p>
     */
    public void setAngle(String Angle) {
        this.Angle = Angle;
    }

    /**
     * Get <p>是否成功执行</p><p>枚举值：</p><ul><li>true： 成功</li></ul> 
     * @return Succeeded <p>是否成功执行</p><p>枚举值：</p><ul><li>true： 成功</li></ul>
     */
    public String getSucceeded() {
        return this.Succeeded;
    }

    /**
     * Set <p>是否成功执行</p><p>枚举值：</p><ul><li>true： 成功</li></ul>
     * @param Succeeded <p>是否成功执行</p><p>枚举值：</p><ul><li>true： 成功</li></ul>
     */
    public void setSucceeded(String Succeeded) {
        this.Succeeded = Succeeded;
    }

    /**
     * Get <p>切题详情</p> 
     * @return QuestionInfo <p>切题详情</p>
     */
    public QuestionInfo getQuestionInfo() {
        return this.QuestionInfo;
    }

    /**
     * Set <p>切题详情</p>
     * @param QuestionInfo <p>切题详情</p>
     */
    public void setQuestionInfo(QuestionInfo QuestionInfo) {
        this.QuestionInfo = QuestionInfo;
    }

    /**
     * Get <p>时间戳（毫秒，UTC）</p><p>枚举值：</p><ul><li>1796283137005： 北京时间（UTC+8）：<strong>2026‑11‑02 11:32:17</strong></li></ul> 
     * @return Timestamp <p>时间戳（毫秒，UTC）</p><p>枚举值：</p><ul><li>1796283137005： 北京时间（UTC+8）：<strong>2026‑11‑02 11:32:17</strong></li></ul>
     */
    public String getTimestamp() {
        return this.Timestamp;
    }

    /**
     * Set <p>时间戳（毫秒，UTC）</p><p>枚举值：</p><ul><li>1796283137005： 北京时间（UTC+8）：<strong>2026‑11‑02 11:32:17</strong></li></ul>
     * @param Timestamp <p>时间戳（毫秒，UTC）</p><p>枚举值：</p><ul><li>1796283137005： 北京时间（UTC+8）：<strong>2026‑11‑02 11:32:17</strong></li></ul>
     */
    public void setTimestamp(String Timestamp) {
        this.Timestamp = Timestamp;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public QuestionAnswerAgentResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuestionAnswerAgentResponse(QuestionAnswerAgentResponse source) {
        if (source.EventType != null) {
            this.EventType = new String(source.EventType);
        }
        if (source.EventIndex != null) {
            this.EventIndex = new String(source.EventIndex);
        }
        if (source.Stage != null) {
            this.Stage = new String(source.Stage);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.DurationMs != null) {
            this.DurationMs = new String(source.DurationMs);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.Width != null) {
            this.Width = new String(source.Width);
        }
        if (source.Height != null) {
            this.Height = new String(source.Height);
        }
        if (source.OrgWidth != null) {
            this.OrgWidth = new String(source.OrgWidth);
        }
        if (source.OrgHeight != null) {
            this.OrgHeight = new String(source.OrgHeight);
        }
        if (source.Angle != null) {
            this.Angle = new String(source.Angle);
        }
        if (source.Succeeded != null) {
            this.Succeeded = new String(source.Succeeded);
        }
        if (source.QuestionInfo != null) {
            this.QuestionInfo = new QuestionInfo(source.QuestionInfo);
        }
        if (source.Timestamp != null) {
            this.Timestamp = new String(source.Timestamp);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EventType", this.EventType);
        this.setParamSimple(map, prefix + "EventIndex", this.EventIndex);
        this.setParamSimple(map, prefix + "Stage", this.Stage);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "DurationMs", this.DurationMs);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamSimple(map, prefix + "OrgWidth", this.OrgWidth);
        this.setParamSimple(map, prefix + "OrgHeight", this.OrgHeight);
        this.setParamSimple(map, prefix + "Angle", this.Angle);
        this.setParamSimple(map, prefix + "Succeeded", this.Succeeded);
        this.setParamObj(map, prefix + "QuestionInfo.", this.QuestionInfo);
        this.setParamSimple(map, prefix + "Timestamp", this.Timestamp);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

