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
package com.tencentcloudapi.alb.v20251030.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RuleAction extends AbstractModel {

    /**
    * <p>转发动作执行顺序，不能重复，按从小到大顺序执行。取值范围：1 ~ 50000。</p>
    */
    @SerializedName("Order")
    @Expose
    private Long Order;

    /**
    * <p>转发动作类型。转发动作必选包含TargetGroup,Redirect,FixedResponse其中一个，并且执行顺序放在最后。</p><p>枚举值：</p><ul><li>TargetGroup： 转发至目标组</li><li>Redirect： 重定向</li><li>FixedResponse： 返回固定内容</li><li>Rewrite： 重写</li><li>InsertHeader： 写入HTTP Header</li><li>RemoveHeader： 删除HTTP Header</li><li>Cors： 跨域</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>固定响应内容配置。</p>
    */
    @SerializedName("FixedResponseConfig")
    @Expose
    private FixedResponseInfo FixedResponseConfig;

    /**
    * <p>插入HTTP Header配置。</p>
    */
    @SerializedName("InsertHeaderConfig")
    @Expose
    private InsertHTTPHeaderInfo InsertHeaderConfig;

    /**
    * <p>重定向配置。除HttpCode外，其他配置不能都使用默认值。</p>
    */
    @SerializedName("RedirectConfig")
    @Expose
    private HTTPRedirectInfo RedirectConfig;

    /**
    * <p>删除HTTP Header配置。</p>
    */
    @SerializedName("RemoveHeaderConfig")
    @Expose
    private RemoveHTTPHeaderInfo RemoveHeaderConfig;

    /**
    * <p>重写配置。</p>
    */
    @SerializedName("RewriteConfig")
    @Expose
    private HTTPRewriteInfo RewriteConfig;

    /**
    * <p>转发目标组配置。</p>
    */
    @SerializedName("TargetGroupConfig")
    @Expose
    private TargetGroupConfig TargetGroupConfig;

    /**
    * <p>CORS跨域配置</p>
    */
    @SerializedName("CorsConfig")
    @Expose
    private CorsConfig CorsConfig;

    /**
     * Get <p>转发动作执行顺序，不能重复，按从小到大顺序执行。取值范围：1 ~ 50000。</p> 
     * @return Order <p>转发动作执行顺序，不能重复，按从小到大顺序执行。取值范围：1 ~ 50000。</p>
     */
    public Long getOrder() {
        return this.Order;
    }

    /**
     * Set <p>转发动作执行顺序，不能重复，按从小到大顺序执行。取值范围：1 ~ 50000。</p>
     * @param Order <p>转发动作执行顺序，不能重复，按从小到大顺序执行。取值范围：1 ~ 50000。</p>
     */
    public void setOrder(Long Order) {
        this.Order = Order;
    }

    /**
     * Get <p>转发动作类型。转发动作必选包含TargetGroup,Redirect,FixedResponse其中一个，并且执行顺序放在最后。</p><p>枚举值：</p><ul><li>TargetGroup： 转发至目标组</li><li>Redirect： 重定向</li><li>FixedResponse： 返回固定内容</li><li>Rewrite： 重写</li><li>InsertHeader： 写入HTTP Header</li><li>RemoveHeader： 删除HTTP Header</li><li>Cors： 跨域</li></ul> 
     * @return Type <p>转发动作类型。转发动作必选包含TargetGroup,Redirect,FixedResponse其中一个，并且执行顺序放在最后。</p><p>枚举值：</p><ul><li>TargetGroup： 转发至目标组</li><li>Redirect： 重定向</li><li>FixedResponse： 返回固定内容</li><li>Rewrite： 重写</li><li>InsertHeader： 写入HTTP Header</li><li>RemoveHeader： 删除HTTP Header</li><li>Cors： 跨域</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>转发动作类型。转发动作必选包含TargetGroup,Redirect,FixedResponse其中一个，并且执行顺序放在最后。</p><p>枚举值：</p><ul><li>TargetGroup： 转发至目标组</li><li>Redirect： 重定向</li><li>FixedResponse： 返回固定内容</li><li>Rewrite： 重写</li><li>InsertHeader： 写入HTTP Header</li><li>RemoveHeader： 删除HTTP Header</li><li>Cors： 跨域</li></ul>
     * @param Type <p>转发动作类型。转发动作必选包含TargetGroup,Redirect,FixedResponse其中一个，并且执行顺序放在最后。</p><p>枚举值：</p><ul><li>TargetGroup： 转发至目标组</li><li>Redirect： 重定向</li><li>FixedResponse： 返回固定内容</li><li>Rewrite： 重写</li><li>InsertHeader： 写入HTTP Header</li><li>RemoveHeader： 删除HTTP Header</li><li>Cors： 跨域</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>固定响应内容配置。</p> 
     * @return FixedResponseConfig <p>固定响应内容配置。</p>
     */
    public FixedResponseInfo getFixedResponseConfig() {
        return this.FixedResponseConfig;
    }

    /**
     * Set <p>固定响应内容配置。</p>
     * @param FixedResponseConfig <p>固定响应内容配置。</p>
     */
    public void setFixedResponseConfig(FixedResponseInfo FixedResponseConfig) {
        this.FixedResponseConfig = FixedResponseConfig;
    }

    /**
     * Get <p>插入HTTP Header配置。</p> 
     * @return InsertHeaderConfig <p>插入HTTP Header配置。</p>
     */
    public InsertHTTPHeaderInfo getInsertHeaderConfig() {
        return this.InsertHeaderConfig;
    }

    /**
     * Set <p>插入HTTP Header配置。</p>
     * @param InsertHeaderConfig <p>插入HTTP Header配置。</p>
     */
    public void setInsertHeaderConfig(InsertHTTPHeaderInfo InsertHeaderConfig) {
        this.InsertHeaderConfig = InsertHeaderConfig;
    }

    /**
     * Get <p>重定向配置。除HttpCode外，其他配置不能都使用默认值。</p> 
     * @return RedirectConfig <p>重定向配置。除HttpCode外，其他配置不能都使用默认值。</p>
     */
    public HTTPRedirectInfo getRedirectConfig() {
        return this.RedirectConfig;
    }

    /**
     * Set <p>重定向配置。除HttpCode外，其他配置不能都使用默认值。</p>
     * @param RedirectConfig <p>重定向配置。除HttpCode外，其他配置不能都使用默认值。</p>
     */
    public void setRedirectConfig(HTTPRedirectInfo RedirectConfig) {
        this.RedirectConfig = RedirectConfig;
    }

    /**
     * Get <p>删除HTTP Header配置。</p> 
     * @return RemoveHeaderConfig <p>删除HTTP Header配置。</p>
     */
    public RemoveHTTPHeaderInfo getRemoveHeaderConfig() {
        return this.RemoveHeaderConfig;
    }

    /**
     * Set <p>删除HTTP Header配置。</p>
     * @param RemoveHeaderConfig <p>删除HTTP Header配置。</p>
     */
    public void setRemoveHeaderConfig(RemoveHTTPHeaderInfo RemoveHeaderConfig) {
        this.RemoveHeaderConfig = RemoveHeaderConfig;
    }

    /**
     * Get <p>重写配置。</p> 
     * @return RewriteConfig <p>重写配置。</p>
     */
    public HTTPRewriteInfo getRewriteConfig() {
        return this.RewriteConfig;
    }

    /**
     * Set <p>重写配置。</p>
     * @param RewriteConfig <p>重写配置。</p>
     */
    public void setRewriteConfig(HTTPRewriteInfo RewriteConfig) {
        this.RewriteConfig = RewriteConfig;
    }

    /**
     * Get <p>转发目标组配置。</p> 
     * @return TargetGroupConfig <p>转发目标组配置。</p>
     */
    public TargetGroupConfig getTargetGroupConfig() {
        return this.TargetGroupConfig;
    }

    /**
     * Set <p>转发目标组配置。</p>
     * @param TargetGroupConfig <p>转发目标组配置。</p>
     */
    public void setTargetGroupConfig(TargetGroupConfig TargetGroupConfig) {
        this.TargetGroupConfig = TargetGroupConfig;
    }

    /**
     * Get <p>CORS跨域配置</p> 
     * @return CorsConfig <p>CORS跨域配置</p>
     */
    public CorsConfig getCorsConfig() {
        return this.CorsConfig;
    }

    /**
     * Set <p>CORS跨域配置</p>
     * @param CorsConfig <p>CORS跨域配置</p>
     */
    public void setCorsConfig(CorsConfig CorsConfig) {
        this.CorsConfig = CorsConfig;
    }

    public RuleAction() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleAction(RuleAction source) {
        if (source.Order != null) {
            this.Order = new Long(source.Order);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.FixedResponseConfig != null) {
            this.FixedResponseConfig = new FixedResponseInfo(source.FixedResponseConfig);
        }
        if (source.InsertHeaderConfig != null) {
            this.InsertHeaderConfig = new InsertHTTPHeaderInfo(source.InsertHeaderConfig);
        }
        if (source.RedirectConfig != null) {
            this.RedirectConfig = new HTTPRedirectInfo(source.RedirectConfig);
        }
        if (source.RemoveHeaderConfig != null) {
            this.RemoveHeaderConfig = new RemoveHTTPHeaderInfo(source.RemoveHeaderConfig);
        }
        if (source.RewriteConfig != null) {
            this.RewriteConfig = new HTTPRewriteInfo(source.RewriteConfig);
        }
        if (source.TargetGroupConfig != null) {
            this.TargetGroupConfig = new TargetGroupConfig(source.TargetGroupConfig);
        }
        if (source.CorsConfig != null) {
            this.CorsConfig = new CorsConfig(source.CorsConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "FixedResponseConfig.", this.FixedResponseConfig);
        this.setParamObj(map, prefix + "InsertHeaderConfig.", this.InsertHeaderConfig);
        this.setParamObj(map, prefix + "RedirectConfig.", this.RedirectConfig);
        this.setParamObj(map, prefix + "RemoveHeaderConfig.", this.RemoveHeaderConfig);
        this.setParamObj(map, prefix + "RewriteConfig.", this.RewriteConfig);
        this.setParamObj(map, prefix + "TargetGroupConfig.", this.TargetGroupConfig);
        this.setParamObj(map, prefix + "CorsConfig.", this.CorsConfig);

    }
}

