package com.anushka.newsapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import com.anushka.newsapp.data.model.Article
import com.anushka.newsapp.databinding.FragmentArticleBinding
import com.anushka.newsapp.viewmodel.NewsViewModel
import com.google.android.material.snackbar.Snackbar

class ArticleFragment : Fragment() {

    private var _binding: FragmentArticleBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: NewsViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = (activity as MainActivity).viewModel

        @Suppress("DEPRECATION")
        val article = arguments?.getSerializable("article") as? Article

        article?.url?.let { url ->
            binding.webView.apply {
                webViewClient = WebViewClient()
                loadUrl(url)
            }
        }

        binding.fab.setOnClickListener {
            article?.let {
                viewModel.saveArticle(it)
                Snackbar.make(view, "Article saved!", Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}