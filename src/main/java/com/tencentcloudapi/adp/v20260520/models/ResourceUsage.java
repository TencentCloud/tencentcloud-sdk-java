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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ResourceUsage extends AbstractModel {

    /**
    * <p>最近7天即将到期的额度</p><p>单位：无</p><p>默认值：0</p>
    */
    @SerializedName("ExpiringQuota")
    @Expose
    private Float ExpiringQuota;

    /**
    * <p>配额上限；未购买时为 0；IsUnlimited 为 true 时该值无意义</p>
    */
    @SerializedName("Quota")
    @Expose
    private Float Quota;

    /**
    * <p>计量单位，同时决定 Quota/Used 的取值范围；枚举值：RESOURCE_UNIT_COUNT(1) 个、RESOURCE_UNIT_BYTE(2) 字节、RESOURCE_UNIT_PU(3) PU（仅此单位允许小数）、RESOURCE_UNIT_QPM(4) 次/分钟、RESOURCE_UNIT_TPM(5) token/分钟、RESOURCE_UNIT_CONCURRENCY(6) 并发路数、RESOURCE_UNIT_COMPUTE_UNIT(7) 计算单元</p><table><tbody><tr><td>枚举项</td><td>枚举值</td><td>描述</td></tr><tr><td>RESOURCE_UNIT_UNSPECIFIED</td><td>0</td><td>未指定</td></tr><tr><td>RESOURCE_UNIT_COUNT</td><td>1</td><td>个（成员、空间、应用、共享知识库数量等）</td></tr><tr><td>RESOURCE_UNIT_BYTE</td><td>2</td><td>字节（知识库容量、云盘容量）</td></tr><tr><td>RESOURCE_UNIT_PU</td><td>3</td><td>PU</td></tr><tr><td>RESOURCE_UNIT_QPM</td><td>4</td><td>次/分钟（应用接口 QPM）</td></tr><tr><td>RESOURCE_UNIT_TPM</td><td>5</td><td>token/分钟（专属 TPM）</td></tr><tr><td>RESOURCE_UNIT_CONCURRENCY</td><td>6</td><td>并发路数（专属并发）</td></tr><tr><td>RESOURCE_UNIT_COMPUTE_UNIT</td><td>7</td><td>计算单元（专属算力）</td></tr></tbody></table>
    */
    @SerializedName("Unit")
    @Expose
    private Long Unit;

    /**
    * <p>已用量；规格型资源（专属并发/专属 TPM/专属算力/应用接口 QPM）无用量概念，恒为 -1</p>
    */
    @SerializedName("Used")
    @Expose
    private Float Used;

    /**
    * <p>计费资源类型</p><p>枚举值：</p><ul><li>1： 套餐包</li><li>2： PU（资源包 PU / PU 扩容包）</li><li>3： 空间数量（工作空间扩容包）</li><li>4： 成员数量（坐席包，基础账号）</li><li>5： 知识库存储容量（知识库扩容包）</li><li>6： 共享知识库数量（知识库数量扩容包）</li><li>7： 应用数量（应用数量扩容包）</li><li>8：  云盘存储容量（云盘容量扩容包）</li><li>9： 应用接口 QPM（应用接口 QPM 并发扩容包）</li><li>10： 专属并发（规格型，无用量）</li><li>11：  专属 TPM（规格型，无用量）</li><li>12： 专属算力/计算单元（规格型，无用量）</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private Long ResourceType;

    /**
    * <p>赠送额度</p><p>单位：无</p><p>默认值：0</p><p>单位：无</p>
    */
    @SerializedName("SendQuota")
    @Expose
    private Float SendQuota;

    /**
    * <p>套餐包额度</p><p>单位：无</p><p>默认值：0</p>
    */
    @SerializedName("PlanQuota")
    @Expose
    private Float PlanQuota;

    /**
     * Get <p>最近7天即将到期的额度</p><p>单位：无</p><p>默认值：0</p> 
     * @return ExpiringQuota <p>最近7天即将到期的额度</p><p>单位：无</p><p>默认值：0</p>
     */
    public Float getExpiringQuota() {
        return this.ExpiringQuota;
    }

    /**
     * Set <p>最近7天即将到期的额度</p><p>单位：无</p><p>默认值：0</p>
     * @param ExpiringQuota <p>最近7天即将到期的额度</p><p>单位：无</p><p>默认值：0</p>
     */
    public void setExpiringQuota(Float ExpiringQuota) {
        this.ExpiringQuota = ExpiringQuota;
    }

    /**
     * Get <p>配额上限；未购买时为 0；IsUnlimited 为 true 时该值无意义</p> 
     * @return Quota <p>配额上限；未购买时为 0；IsUnlimited 为 true 时该值无意义</p>
     */
    public Float getQuota() {
        return this.Quota;
    }

    /**
     * Set <p>配额上限；未购买时为 0；IsUnlimited 为 true 时该值无意义</p>
     * @param Quota <p>配额上限；未购买时为 0；IsUnlimited 为 true 时该值无意义</p>
     */
    public void setQuota(Float Quota) {
        this.Quota = Quota;
    }

    /**
     * Get <p>计量单位，同时决定 Quota/Used 的取值范围；枚举值：RESOURCE_UNIT_COUNT(1) 个、RESOURCE_UNIT_BYTE(2) 字节、RESOURCE_UNIT_PU(3) PU（仅此单位允许小数）、RESOURCE_UNIT_QPM(4) 次/分钟、RESOURCE_UNIT_TPM(5) token/分钟、RESOURCE_UNIT_CONCURRENCY(6) 并发路数、RESOURCE_UNIT_COMPUTE_UNIT(7) 计算单元</p><table><tbody><tr><td>枚举项</td><td>枚举值</td><td>描述</td></tr><tr><td>RESOURCE_UNIT_UNSPECIFIED</td><td>0</td><td>未指定</td></tr><tr><td>RESOURCE_UNIT_COUNT</td><td>1</td><td>个（成员、空间、应用、共享知识库数量等）</td></tr><tr><td>RESOURCE_UNIT_BYTE</td><td>2</td><td>字节（知识库容量、云盘容量）</td></tr><tr><td>RESOURCE_UNIT_PU</td><td>3</td><td>PU</td></tr><tr><td>RESOURCE_UNIT_QPM</td><td>4</td><td>次/分钟（应用接口 QPM）</td></tr><tr><td>RESOURCE_UNIT_TPM</td><td>5</td><td>token/分钟（专属 TPM）</td></tr><tr><td>RESOURCE_UNIT_CONCURRENCY</td><td>6</td><td>并发路数（专属并发）</td></tr><tr><td>RESOURCE_UNIT_COMPUTE_UNIT</td><td>7</td><td>计算单元（专属算力）</td></tr></tbody></table> 
     * @return Unit <p>计量单位，同时决定 Quota/Used 的取值范围；枚举值：RESOURCE_UNIT_COUNT(1) 个、RESOURCE_UNIT_BYTE(2) 字节、RESOURCE_UNIT_PU(3) PU（仅此单位允许小数）、RESOURCE_UNIT_QPM(4) 次/分钟、RESOURCE_UNIT_TPM(5) token/分钟、RESOURCE_UNIT_CONCURRENCY(6) 并发路数、RESOURCE_UNIT_COMPUTE_UNIT(7) 计算单元</p><table><tbody><tr><td>枚举项</td><td>枚举值</td><td>描述</td></tr><tr><td>RESOURCE_UNIT_UNSPECIFIED</td><td>0</td><td>未指定</td></tr><tr><td>RESOURCE_UNIT_COUNT</td><td>1</td><td>个（成员、空间、应用、共享知识库数量等）</td></tr><tr><td>RESOURCE_UNIT_BYTE</td><td>2</td><td>字节（知识库容量、云盘容量）</td></tr><tr><td>RESOURCE_UNIT_PU</td><td>3</td><td>PU</td></tr><tr><td>RESOURCE_UNIT_QPM</td><td>4</td><td>次/分钟（应用接口 QPM）</td></tr><tr><td>RESOURCE_UNIT_TPM</td><td>5</td><td>token/分钟（专属 TPM）</td></tr><tr><td>RESOURCE_UNIT_CONCURRENCY</td><td>6</td><td>并发路数（专属并发）</td></tr><tr><td>RESOURCE_UNIT_COMPUTE_UNIT</td><td>7</td><td>计算单元（专属算力）</td></tr></tbody></table>
     */
    public Long getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>计量单位，同时决定 Quota/Used 的取值范围；枚举值：RESOURCE_UNIT_COUNT(1) 个、RESOURCE_UNIT_BYTE(2) 字节、RESOURCE_UNIT_PU(3) PU（仅此单位允许小数）、RESOURCE_UNIT_QPM(4) 次/分钟、RESOURCE_UNIT_TPM(5) token/分钟、RESOURCE_UNIT_CONCURRENCY(6) 并发路数、RESOURCE_UNIT_COMPUTE_UNIT(7) 计算单元</p><table><tbody><tr><td>枚举项</td><td>枚举值</td><td>描述</td></tr><tr><td>RESOURCE_UNIT_UNSPECIFIED</td><td>0</td><td>未指定</td></tr><tr><td>RESOURCE_UNIT_COUNT</td><td>1</td><td>个（成员、空间、应用、共享知识库数量等）</td></tr><tr><td>RESOURCE_UNIT_BYTE</td><td>2</td><td>字节（知识库容量、云盘容量）</td></tr><tr><td>RESOURCE_UNIT_PU</td><td>3</td><td>PU</td></tr><tr><td>RESOURCE_UNIT_QPM</td><td>4</td><td>次/分钟（应用接口 QPM）</td></tr><tr><td>RESOURCE_UNIT_TPM</td><td>5</td><td>token/分钟（专属 TPM）</td></tr><tr><td>RESOURCE_UNIT_CONCURRENCY</td><td>6</td><td>并发路数（专属并发）</td></tr><tr><td>RESOURCE_UNIT_COMPUTE_UNIT</td><td>7</td><td>计算单元（专属算力）</td></tr></tbody></table>
     * @param Unit <p>计量单位，同时决定 Quota/Used 的取值范围；枚举值：RESOURCE_UNIT_COUNT(1) 个、RESOURCE_UNIT_BYTE(2) 字节、RESOURCE_UNIT_PU(3) PU（仅此单位允许小数）、RESOURCE_UNIT_QPM(4) 次/分钟、RESOURCE_UNIT_TPM(5) token/分钟、RESOURCE_UNIT_CONCURRENCY(6) 并发路数、RESOURCE_UNIT_COMPUTE_UNIT(7) 计算单元</p><table><tbody><tr><td>枚举项</td><td>枚举值</td><td>描述</td></tr><tr><td>RESOURCE_UNIT_UNSPECIFIED</td><td>0</td><td>未指定</td></tr><tr><td>RESOURCE_UNIT_COUNT</td><td>1</td><td>个（成员、空间、应用、共享知识库数量等）</td></tr><tr><td>RESOURCE_UNIT_BYTE</td><td>2</td><td>字节（知识库容量、云盘容量）</td></tr><tr><td>RESOURCE_UNIT_PU</td><td>3</td><td>PU</td></tr><tr><td>RESOURCE_UNIT_QPM</td><td>4</td><td>次/分钟（应用接口 QPM）</td></tr><tr><td>RESOURCE_UNIT_TPM</td><td>5</td><td>token/分钟（专属 TPM）</td></tr><tr><td>RESOURCE_UNIT_CONCURRENCY</td><td>6</td><td>并发路数（专属并发）</td></tr><tr><td>RESOURCE_UNIT_COMPUTE_UNIT</td><td>7</td><td>计算单元（专属算力）</td></tr></tbody></table>
     */
    public void setUnit(Long Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>已用量；规格型资源（专属并发/专属 TPM/专属算力/应用接口 QPM）无用量概念，恒为 -1</p> 
     * @return Used <p>已用量；规格型资源（专属并发/专属 TPM/专属算力/应用接口 QPM）无用量概念，恒为 -1</p>
     */
    public Float getUsed() {
        return this.Used;
    }

    /**
     * Set <p>已用量；规格型资源（专属并发/专属 TPM/专属算力/应用接口 QPM）无用量概念，恒为 -1</p>
     * @param Used <p>已用量；规格型资源（专属并发/专属 TPM/专属算力/应用接口 QPM）无用量概念，恒为 -1</p>
     */
    public void setUsed(Float Used) {
        this.Used = Used;
    }

    /**
     * Get <p>计费资源类型</p><p>枚举值：</p><ul><li>1： 套餐包</li><li>2： PU（资源包 PU / PU 扩容包）</li><li>3： 空间数量（工作空间扩容包）</li><li>4： 成员数量（坐席包，基础账号）</li><li>5： 知识库存储容量（知识库扩容包）</li><li>6： 共享知识库数量（知识库数量扩容包）</li><li>7： 应用数量（应用数量扩容包）</li><li>8：  云盘存储容量（云盘容量扩容包）</li><li>9： 应用接口 QPM（应用接口 QPM 并发扩容包）</li><li>10： 专属并发（规格型，无用量）</li><li>11：  专属 TPM（规格型，无用量）</li><li>12： 专属算力/计算单元（规格型，无用量）</li></ul> 
     * @return ResourceType <p>计费资源类型</p><p>枚举值：</p><ul><li>1： 套餐包</li><li>2： PU（资源包 PU / PU 扩容包）</li><li>3： 空间数量（工作空间扩容包）</li><li>4： 成员数量（坐席包，基础账号）</li><li>5： 知识库存储容量（知识库扩容包）</li><li>6： 共享知识库数量（知识库数量扩容包）</li><li>7： 应用数量（应用数量扩容包）</li><li>8：  云盘存储容量（云盘容量扩容包）</li><li>9： 应用接口 QPM（应用接口 QPM 并发扩容包）</li><li>10： 专属并发（规格型，无用量）</li><li>11：  专属 TPM（规格型，无用量）</li><li>12： 专属算力/计算单元（规格型，无用量）</li></ul>
     */
    public Long getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>计费资源类型</p><p>枚举值：</p><ul><li>1： 套餐包</li><li>2： PU（资源包 PU / PU 扩容包）</li><li>3： 空间数量（工作空间扩容包）</li><li>4： 成员数量（坐席包，基础账号）</li><li>5： 知识库存储容量（知识库扩容包）</li><li>6： 共享知识库数量（知识库数量扩容包）</li><li>7： 应用数量（应用数量扩容包）</li><li>8：  云盘存储容量（云盘容量扩容包）</li><li>9： 应用接口 QPM（应用接口 QPM 并发扩容包）</li><li>10： 专属并发（规格型，无用量）</li><li>11：  专属 TPM（规格型，无用量）</li><li>12： 专属算力/计算单元（规格型，无用量）</li></ul>
     * @param ResourceType <p>计费资源类型</p><p>枚举值：</p><ul><li>1： 套餐包</li><li>2： PU（资源包 PU / PU 扩容包）</li><li>3： 空间数量（工作空间扩容包）</li><li>4： 成员数量（坐席包，基础账号）</li><li>5： 知识库存储容量（知识库扩容包）</li><li>6： 共享知识库数量（知识库数量扩容包）</li><li>7： 应用数量（应用数量扩容包）</li><li>8：  云盘存储容量（云盘容量扩容包）</li><li>9： 应用接口 QPM（应用接口 QPM 并发扩容包）</li><li>10： 专属并发（规格型，无用量）</li><li>11：  专属 TPM（规格型，无用量）</li><li>12： 专属算力/计算单元（规格型，无用量）</li></ul>
     */
    public void setResourceType(Long ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>赠送额度</p><p>单位：无</p><p>默认值：0</p><p>单位：无</p> 
     * @return SendQuota <p>赠送额度</p><p>单位：无</p><p>默认值：0</p><p>单位：无</p>
     */
    public Float getSendQuota() {
        return this.SendQuota;
    }

    /**
     * Set <p>赠送额度</p><p>单位：无</p><p>默认值：0</p><p>单位：无</p>
     * @param SendQuota <p>赠送额度</p><p>单位：无</p><p>默认值：0</p><p>单位：无</p>
     */
    public void setSendQuota(Float SendQuota) {
        this.SendQuota = SendQuota;
    }

    /**
     * Get <p>套餐包额度</p><p>单位：无</p><p>默认值：0</p> 
     * @return PlanQuota <p>套餐包额度</p><p>单位：无</p><p>默认值：0</p>
     */
    public Float getPlanQuota() {
        return this.PlanQuota;
    }

    /**
     * Set <p>套餐包额度</p><p>单位：无</p><p>默认值：0</p>
     * @param PlanQuota <p>套餐包额度</p><p>单位：无</p><p>默认值：0</p>
     */
    public void setPlanQuota(Float PlanQuota) {
        this.PlanQuota = PlanQuota;
    }

    public ResourceUsage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourceUsage(ResourceUsage source) {
        if (source.ExpiringQuota != null) {
            this.ExpiringQuota = new Float(source.ExpiringQuota);
        }
        if (source.Quota != null) {
            this.Quota = new Float(source.Quota);
        }
        if (source.Unit != null) {
            this.Unit = new Long(source.Unit);
        }
        if (source.Used != null) {
            this.Used = new Float(source.Used);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new Long(source.ResourceType);
        }
        if (source.SendQuota != null) {
            this.SendQuota = new Float(source.SendQuota);
        }
        if (source.PlanQuota != null) {
            this.PlanQuota = new Float(source.PlanQuota);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ExpiringQuota", this.ExpiringQuota);
        this.setParamSimple(map, prefix + "Quota", this.Quota);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "Used", this.Used);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "SendQuota", this.SendQuota);
        this.setParamSimple(map, prefix + "PlanQuota", this.PlanQuota);

    }
}

