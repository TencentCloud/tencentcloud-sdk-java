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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateLogUsageDetailExportRequest extends AbstractModel {

    /**
    * <p>起始时间，RFC3339 格式（例如：2026-10-01T00:00:00+08:00）。最大 32 字符。必填。</p>
    */
    @SerializedName("From")
    @Expose
    private String From;

    /**
    * <p>结束时间，RFC3339 格式（例如：2026-10-02T00:00:00+08:00）。最大 32 字符。必填，且必须晚于 From。</p>
    */
    @SerializedName("To")
    @Expose
    private String To;

    /**
    * <p>服务类型。必填。取值：</p><ul><li>tokenhub：TokenHub 按量付费</li><li>token_plan_personal_common：TokenPlan 个人版</li><li>token_plan_personal_hy：TokenPlan 个人版（混元）</li><li>token_plan_enterprise：TokenPlan 企业版</li></ul>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>排序方向。取值：</p><ul><li>asc：按时间升序</li><li>desc：按时间降序（默认）</li></ul>
    */
    @SerializedName("Sort")
    @Expose
    private String Sort;

    /**
    * <p>在线推理服务 ID（endpoint id）。选填，仅 tokenhub 场景生效。可通过 DescribeEndpointList 接口获取。</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>套餐 ID。选填，仅 token_plan_enterprise 场景生效。可通过 DescribeTokenPlanList 接口获取。</p>
    */
    @SerializedName("TeamId")
    @Expose
    private String TeamId;

    /**
    * <p>APIKey ID 精确过滤。选填。可通过 DescribeApiKeyList 或 DescribeTokenPlanApiKeyList 接口获取。</p>
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * <p>HTTP 状态码过滤（如 200、429）。选填，仅 tokenhub 场景生效。取值为三位数字字符串。</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>模糊搜索关键字（匹配 request_id / api_key_id 等）。选填。支持字母、数字、点、下划线和中划线，最大 128 字符。</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>模型分类过滤。选填。取值：llm / embedding / multimodal / vision / speech。</p>
    */
    @SerializedName("ModelType")
    @Expose
    private String ModelType;

    /**
    * <p>模型 ID 精确过滤（如 glm-4.5-turbo）。选填。可通过 DescribeModelList 接口获取。</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
     * Get <p>起始时间，RFC3339 格式（例如：2026-10-01T00:00:00+08:00）。最大 32 字符。必填。</p> 
     * @return From <p>起始时间，RFC3339 格式（例如：2026-10-01T00:00:00+08:00）。最大 32 字符。必填。</p>
     */
    public String getFrom() {
        return this.From;
    }

    /**
     * Set <p>起始时间，RFC3339 格式（例如：2026-10-01T00:00:00+08:00）。最大 32 字符。必填。</p>
     * @param From <p>起始时间，RFC3339 格式（例如：2026-10-01T00:00:00+08:00）。最大 32 字符。必填。</p>
     */
    public void setFrom(String From) {
        this.From = From;
    }

    /**
     * Get <p>结束时间，RFC3339 格式（例如：2026-10-02T00:00:00+08:00）。最大 32 字符。必填，且必须晚于 From。</p> 
     * @return To <p>结束时间，RFC3339 格式（例如：2026-10-02T00:00:00+08:00）。最大 32 字符。必填，且必须晚于 From。</p>
     */
    public String getTo() {
        return this.To;
    }

    /**
     * Set <p>结束时间，RFC3339 格式（例如：2026-10-02T00:00:00+08:00）。最大 32 字符。必填，且必须晚于 From。</p>
     * @param To <p>结束时间，RFC3339 格式（例如：2026-10-02T00:00:00+08:00）。最大 32 字符。必填，且必须晚于 From。</p>
     */
    public void setTo(String To) {
        this.To = To;
    }

    /**
     * Get <p>服务类型。必填。取值：</p><ul><li>tokenhub：TokenHub 按量付费</li><li>token_plan_personal_common：TokenPlan 个人版</li><li>token_plan_personal_hy：TokenPlan 个人版（混元）</li><li>token_plan_enterprise：TokenPlan 企业版</li></ul> 
     * @return ServiceType <p>服务类型。必填。取值：</p><ul><li>tokenhub：TokenHub 按量付费</li><li>token_plan_personal_common：TokenPlan 个人版</li><li>token_plan_personal_hy：TokenPlan 个人版（混元）</li><li>token_plan_enterprise：TokenPlan 企业版</li></ul>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>服务类型。必填。取值：</p><ul><li>tokenhub：TokenHub 按量付费</li><li>token_plan_personal_common：TokenPlan 个人版</li><li>token_plan_personal_hy：TokenPlan 个人版（混元）</li><li>token_plan_enterprise：TokenPlan 企业版</li></ul>
     * @param ServiceType <p>服务类型。必填。取值：</p><ul><li>tokenhub：TokenHub 按量付费</li><li>token_plan_personal_common：TokenPlan 个人版</li><li>token_plan_personal_hy：TokenPlan 个人版（混元）</li><li>token_plan_enterprise：TokenPlan 企业版</li></ul>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>排序方向。取值：</p><ul><li>asc：按时间升序</li><li>desc：按时间降序（默认）</li></ul> 
     * @return Sort <p>排序方向。取值：</p><ul><li>asc：按时间升序</li><li>desc：按时间降序（默认）</li></ul>
     */
    public String getSort() {
        return this.Sort;
    }

    /**
     * Set <p>排序方向。取值：</p><ul><li>asc：按时间升序</li><li>desc：按时间降序（默认）</li></ul>
     * @param Sort <p>排序方向。取值：</p><ul><li>asc：按时间升序</li><li>desc：按时间降序（默认）</li></ul>
     */
    public void setSort(String Sort) {
        this.Sort = Sort;
    }

    /**
     * Get <p>在线推理服务 ID（endpoint id）。选填，仅 tokenhub 场景生效。可通过 DescribeEndpointList 接口获取。</p> 
     * @return ServiceId <p>在线推理服务 ID（endpoint id）。选填，仅 tokenhub 场景生效。可通过 DescribeEndpointList 接口获取。</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>在线推理服务 ID（endpoint id）。选填，仅 tokenhub 场景生效。可通过 DescribeEndpointList 接口获取。</p>
     * @param ServiceId <p>在线推理服务 ID（endpoint id）。选填，仅 tokenhub 场景生效。可通过 DescribeEndpointList 接口获取。</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>套餐 ID。选填，仅 token_plan_enterprise 场景生效。可通过 DescribeTokenPlanList 接口获取。</p> 
     * @return TeamId <p>套餐 ID。选填，仅 token_plan_enterprise 场景生效。可通过 DescribeTokenPlanList 接口获取。</p>
     */
    public String getTeamId() {
        return this.TeamId;
    }

    /**
     * Set <p>套餐 ID。选填，仅 token_plan_enterprise 场景生效。可通过 DescribeTokenPlanList 接口获取。</p>
     * @param TeamId <p>套餐 ID。选填，仅 token_plan_enterprise 场景生效。可通过 DescribeTokenPlanList 接口获取。</p>
     */
    public void setTeamId(String TeamId) {
        this.TeamId = TeamId;
    }

    /**
     * Get <p>APIKey ID 精确过滤。选填。可通过 DescribeApiKeyList 或 DescribeTokenPlanApiKeyList 接口获取。</p> 
     * @return ApiKeyId <p>APIKey ID 精确过滤。选填。可通过 DescribeApiKeyList 或 DescribeTokenPlanApiKeyList 接口获取。</p>
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set <p>APIKey ID 精确过滤。选填。可通过 DescribeApiKeyList 或 DescribeTokenPlanApiKeyList 接口获取。</p>
     * @param ApiKeyId <p>APIKey ID 精确过滤。选填。可通过 DescribeApiKeyList 或 DescribeTokenPlanApiKeyList 接口获取。</p>
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get <p>HTTP 状态码过滤（如 200、429）。选填，仅 tokenhub 场景生效。取值为三位数字字符串。</p> 
     * @return Status <p>HTTP 状态码过滤（如 200、429）。选填，仅 tokenhub 场景生效。取值为三位数字字符串。</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>HTTP 状态码过滤（如 200、429）。选填，仅 tokenhub 场景生效。取值为三位数字字符串。</p>
     * @param Status <p>HTTP 状态码过滤（如 200、429）。选填，仅 tokenhub 场景生效。取值为三位数字字符串。</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>模糊搜索关键字（匹配 request_id / api_key_id 等）。选填。支持字母、数字、点、下划线和中划线，最大 128 字符。</p> 
     * @return Keyword <p>模糊搜索关键字（匹配 request_id / api_key_id 等）。选填。支持字母、数字、点、下划线和中划线，最大 128 字符。</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>模糊搜索关键字（匹配 request_id / api_key_id 等）。选填。支持字母、数字、点、下划线和中划线，最大 128 字符。</p>
     * @param Keyword <p>模糊搜索关键字（匹配 request_id / api_key_id 等）。选填。支持字母、数字、点、下划线和中划线，最大 128 字符。</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>模型分类过滤。选填。取值：llm / embedding / multimodal / vision / speech。</p> 
     * @return ModelType <p>模型分类过滤。选填。取值：llm / embedding / multimodal / vision / speech。</p>
     */
    public String getModelType() {
        return this.ModelType;
    }

    /**
     * Set <p>模型分类过滤。选填。取值：llm / embedding / multimodal / vision / speech。</p>
     * @param ModelType <p>模型分类过滤。选填。取值：llm / embedding / multimodal / vision / speech。</p>
     */
    public void setModelType(String ModelType) {
        this.ModelType = ModelType;
    }

    /**
     * Get <p>模型 ID 精确过滤（如 glm-4.5-turbo）。选填。可通过 DescribeModelList 接口获取。</p> 
     * @return ModelId <p>模型 ID 精确过滤（如 glm-4.5-turbo）。选填。可通过 DescribeModelList 接口获取。</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>模型 ID 精确过滤（如 glm-4.5-turbo）。选填。可通过 DescribeModelList 接口获取。</p>
     * @param ModelId <p>模型 ID 精确过滤（如 glm-4.5-turbo）。选填。可通过 DescribeModelList 接口获取。</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    public CreateLogUsageDetailExportRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateLogUsageDetailExportRequest(CreateLogUsageDetailExportRequest source) {
        if (source.From != null) {
            this.From = new String(source.From);
        }
        if (source.To != null) {
            this.To = new String(source.To);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new String(source.ServiceType);
        }
        if (source.Sort != null) {
            this.Sort = new String(source.Sort);
        }
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.TeamId != null) {
            this.TeamId = new String(source.TeamId);
        }
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.ModelType != null) {
            this.ModelType = new String(source.ModelType);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "From", this.From);
        this.setParamSimple(map, prefix + "To", this.To);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "Sort", this.Sort);
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "TeamId", this.TeamId);
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "ModelType", this.ModelType);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);

    }
}

